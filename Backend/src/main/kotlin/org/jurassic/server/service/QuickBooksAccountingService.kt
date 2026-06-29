package org.jurassic.server.service

import kotlinx.coroutines.reactive.awaitSingle
import org.jurassic.server.config.QuickBooksConfig
import org.jurassic.server.dto.*
import org.slf4j.LoggerFactory
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.WebClientResponseException
import java.net.URLEncoder

@Service
class QuickBooksAccountingService(
    private val webClientBuilder: WebClient.Builder,
    private val quickBooksConfig: QuickBooksConfig,
    private val quickBooksOAuthService: QuickBooksOAuthService
) {
    
    private val logger = LoggerFactory.getLogger(QuickBooksAccountingService::class.java)
    private val webClient = webClientBuilder.build()
    
    init {
        logger.info("🚀 QuickBooks Accounting Service initialized")
        logger.info("📊 Environment: ${quickBooksConfig.getEnvironmentInfo()}")
        logger.info("🌐 Payments URL: ${quickBooksConfig.resolvePaymentsUrl()}")
        logger.info("📚 Accounting URL: ${quickBooksConfig.resolveAccountingUrl()}")
        logger.info("🔐 OAuth URL: ${quickBooksConfig.getOAuthBaseUrl()}")
    }
    
    private fun getAccountingBaseUrl(): String = quickBooksConfig.resolveAccountingUrl()
    
    private fun getAccountingHost(): String = quickBooksConfig.resolveAccountingUrl().removePrefix("https://")

    private suspend fun verifyAccountExists(realmId: String, accountId: String): Boolean {
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")
        
        return try {
            webClient.get()
                .uri("${getAccountingBaseUrl()}/v3/company/$realmId/account/$accountId")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .bodyToMono(Map::class.java)
                .awaitSingle()
            true
        } catch (e: Exception) {
            logger.warn("Account verification failed for ID $accountId: ${e.message}")
            false
        }
    }

    private suspend fun findIncomeAccountRef(realmId: String): QuickBooksReference {
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")

        // Get all income accounts and verify they actually exist
        val incomeQuery = "SELECT Id, Name, AccountSubType, Active FROM Account WHERE AccountType = 'Income' AND Active = true ORDER BY Name"
        val fallbackResp = webClient.get()
            .uri { b ->
                b.scheme("https")
                    .host(getAccountingHost())
                    .path("/v3/company/$realmId/query")
                    .queryParam("query", incomeQuery)
                    .build()
            }
            .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
            .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
            .retrieve()
            .bodyToMono(Map::class.java)
            .awaitSingle()

        val accounts = ((fallbackResp["QueryResponse"] as? Map<*, *>)?.get("Account") as? List<Map<String, Any>>)
        logger.info("Income account query returned ${accounts?.size ?: 0} accounts: ${accounts?.map { "${it["Name"]} (Id=${it["Id"]}, Active=${it["Active"]}, SubType=${it["AccountSubType"]})" }}")
        
        if (accounts.isNullOrEmpty()) {
            throw RuntimeException("No active income accounts found in QuickBooks company")
        }
        
        // Try preferred names first, but verify they actually exist
        val preferredNames = setOf("Sales of Product Income", "Service/Fee Income", "Service Income")
        for (account in accounts) {
            val accountName = account["Name"] as? String ?: continue
            val accountId = account["Id"] as? String ?: continue
            
            if (preferredNames.contains(accountName)) {
                logger.info("Checking preferred account: $accountName (Id=$accountId)")
                if (verifyAccountExists(realmId, accountId)) {
                    val chosen = QuickBooksReference(value = accountId, name = accountName)
                    logger.info("Using verified preferred income account: ${chosen.name} (Id=${chosen.value})")
                    return chosen
                } else {
                    logger.warn("Preferred account $accountName (Id=$accountId) failed verification, trying next...")
                }
            }
        }
        
        // Fallback to any working account with preferred subtypes
        val preferredSubtypes = setOf("ServiceFeeIncome", "SalesOfProductIncome", "OtherPrimaryIncome")
        for (account in accounts) {
            val accountSubType = account["AccountSubType"] as? String
            val accountName = account["Name"] as? String ?: continue
            val accountId = account["Id"] as? String ?: continue
            
            if (preferredSubtypes.contains(accountSubType)) {
                logger.info("Checking preferred subtype account: $accountName (Id=$accountId)")
                if (verifyAccountExists(realmId, accountId)) {
                    val chosen = QuickBooksReference(value = accountId, name = accountName)
                    logger.info("Using verified subtype income account: ${chosen.name} (Id=${chosen.value})")
                    return chosen
                }
            }
        }
        
        // Final fallback - try any income account
        for (account in accounts) {
            val accountName = account["Name"] as? String ?: continue
            val accountId = account["Id"] as? String ?: continue
            
            logger.info("Checking any income account: $accountName (Id=$accountId)")
            if (verifyAccountExists(realmId, accountId)) {
                val chosen = QuickBooksReference(value = accountId, name = accountName)
                logger.info("Using any verified income account: ${chosen.name} (Id=${chosen.value})")
                return chosen
            }
        }
        
        throw RuntimeException("No verifiable income accounts found in QuickBooks company")
    }

    private suspend fun queryCustomerRefByDisplayName(realmId: String, displayName: String): QuickBooksReference? {
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")
        // Escape single quotes per QBO SQL rules by doubling them
        val safeName = displayName.replace("'", "''")
        val query = "SELECT Id, DisplayName FROM Customer WHERE DisplayName = '$safeName'"
        return try {
            val queryResponse = webClient.get()
                .uri { b ->
                    b.scheme("https")
                        .host(getAccountingHost())
                        .path("/v3/company/$realmId/query")
                        .queryParam("query", query)
                        .build()
                }
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .bodyToMono(Map::class.java)
                .awaitSingle()

            val customers = ((queryResponse["QueryResponse"] as? Map<*, *>)?.get("Customer") as? List<Map<String, Any>>)
            val first = customers?.firstOrNull() ?: return null
            QuickBooksReference(value = first["Id"] as String, name = first["DisplayName"] as? String)
        } catch (e: WebClientResponseException) {
            logger.error("Failed to query customer by DisplayName: ${e.responseBodyAsString}")
            null
        }
    }

    private suspend fun queryCustomerRefByEmail(realmId: String, email: String): QuickBooksReference? {
        if (email.isBlank()) return null
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")
        val safeEmail = email.replace("'", "''")
        val query = "SELECT Id, DisplayName FROM Customer WHERE PrimaryEmailAddr = '$safeEmail'"
        return try {
            val queryResponse = webClient.get()
                .uri { b ->
                    b.scheme("https")
                        .host(getAccountingHost())
                        .path("/v3/company/$realmId/query")
                        .queryParam("query", query)
                        .build()
                }
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .bodyToMono(Map::class.java)
                .awaitSingle()

            val customers = ((queryResponse["QueryResponse"] as? Map<*, *>)?.get("Customer") as? List<Map<String, Any>>)
            val first = customers?.firstOrNull() ?: return null
            QuickBooksReference(value = first["Id"] as String, name = first["DisplayName"] as? String)
        } catch (e: WebClientResponseException) {
            logger.error("Failed to query customer by email: ${e.responseBodyAsString}")
            null
        }
    }

    private suspend fun findOrCreateCustomerRef(realmId: String, displayName: String, email: String): QuickBooksReference {
        // Sanitize: collapse whitespace, fall back to email-prefix if blank.
        // Without this, a missing first or last name reaches QB as "John " or " " and creates malformed customers.
        val sanitizedName = displayName
            .split("\\s+".toRegex())
            .filter { it.isNotBlank() }
            .joinToString(" ")
            .ifEmpty { email.substringBefore("@").ifEmpty { "Guest" } }

        // Email is the stable identifier — display names can drift (capitalization, suffixes).
        queryCustomerRefByEmail(realmId, email)?.let {
            logger.info("Found existing customer by email: ${it.name} (Id=${it.value})")
            return it
        }

        queryCustomerRefByDisplayName(realmId, sanitizedName)?.let {
            logger.info("Found existing customer by display name: ${it.name} (Id=${it.value})")
            return it
        }

        return try {
            val created = createCustomer(realmId, QuickBooksCustomerCreate(
                displayName = sanitizedName,
                primaryEmailAddr = if (email.isNotBlank()) QuickBooksEmailAddress(email) else null
            ))
            logger.info("Created new customer: ${created.displayName} (Id=${created.id})")
            QuickBooksReference(value = created.id, name = created.displayName)
        } catch (e: RuntimeException) {
            if (e.message?.contains("Duplicate Name Exists", ignoreCase = true) == true ||
                e.message?.contains("code:\"6240\"", ignoreCase = true) == true) {
                queryCustomerRefByEmail(realmId, email)
                    ?: queryCustomerRefByDisplayName(realmId, sanitizedName)
                    ?: throw e
            } else {
                throw e
            }
        }
    }
    
    suspend fun createCustomer(realmId: String, customer: QuickBooksCustomerCreate): QuickBooksCustomerResponse {
        logger.info("Creating customer in QuickBooks for realm: $realmId")
        
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")
        
        return try {
            val response = webClient.post()
                .uri("${getAccountingBaseUrl()}/v3/company/$realmId/customer")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(customer)
                .retrieve()
                .bodyToMono(QuickBooksCustomerWrapper::class.java)
                .awaitSingle()
            
            response.customer
        } catch (e: WebClientResponseException) {
            logger.error("Failed to create customer: ${e.responseBodyAsString}")
            throw RuntimeException("Customer creation failed: ${e.message}")
        }
    }
    
    suspend fun getOrCreateFishingTripItem(realmId: String): QuickBooksItemResponse {
        logger.info("Getting or creating fishing trip item for realm: $realmId")
        
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")
        
        return try {
            // First, try to find existing item
            val queryString = "SELECT Id, Name, SyncToken FROM Item WHERE Name = 'Fishing Trip'"
            val queryResponse = webClient.get()
                .uri { b ->
                    b.scheme("https")
                        .host(getAccountingHost())
                        .path("/v3/company/$realmId/query")
                        .queryParam("query", queryString)
                        .build()
                }
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .bodyToMono(Map::class.java)
                .awaitSingle()
            
            val existingItems = ((queryResponse["QueryResponse"] as? Map<*, *>)?.get("Item") as? List<Map<String, Any>>)
            logger.info("Existing item query returned: $existingItems")
            
            if (!existingItems.isNullOrEmpty()) {
                val itemData = existingItems.first()
                val id = itemData["Id"] as? String
                val name = itemData["Name"] as? String
                val syncToken = itemData["SyncToken"] as? String
                
                if (id != null && name != null && syncToken != null) {
                    logger.info("Found existing fishing trip item: $name (Id=$id)")
                    return QuickBooksItemResponse(
                        id = id,
                        name = name,
                        syncToken = syncToken,
                        domain = "QBO", // Default value for existing items
                        sparse = false   // Default value for existing items
                    )
                } else {
                    logger.warn("Existing item found but has null fields: id=$id, name=$name, syncToken=$syncToken")
                }
            } else {
                logger.info("No existing fishing trip item found, will create new one")
            }
            
            // Create new item if not found; include IncomeAccountRef as required
            val incomeRef = findIncomeAccountRef(realmId)
            logger.info("Creating item with IncomeAccountRef: ${incomeRef.name} (Id=${incomeRef.value})")
            val newItem = QuickBooksItem(
                name = "Fishing Trip",
                type = "Service",
                incomeAccountRef = incomeRef
            )
            logger.info("Item creation payload: $newItem")
            
            val createResponse = webClient.post()
                .uri("${getAccountingBaseUrl()}/v3/company/$realmId/item")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(newItem)
                .retrieve()
                .bodyToMono(QuickBooksItemWrapper::class.java)
                .awaitSingle()
            
            if (createResponse.item == null) {
                throw RuntimeException("QuickBooks item creation response is null")
            }
            
            logger.info("Successfully created new fishing trip item: ${createResponse.item.name} (Id=${createResponse.item.id})")
            createResponse.item
        } catch (e: WebClientResponseException) {
            logger.error("Failed to get or create item: ${e.responseBodyAsString}")
            logger.error("Response status: ${e.statusCode}")
            logger.error("Response headers: ${e.headers}")
            throw RuntimeException("Item creation failed: ${e.message} - Status: ${e.statusCode}")
        } catch (e: Exception) {
            logger.error("Unexpected error in getOrCreateFishingTripItem: ${e.message}", e)
            throw RuntimeException("Item creation failed: ${e.message}")
        }
    }

    suspend fun createPartialPaymentInvoice(
        realmId: String,
        customerName: String,
        customerEmail: String,
        amount: Double,
        totalAmount: Double,
        paymentId: String,
        description: String,
        bookingDate: String? = null,
        billAddr: QuickBooksAccountingAddress? = null,
        billEmail: String? = null
    ): QuickBooksInvoiceResponse {
        logger.info("Recording booking in QB: charge=$paymentId, deposit=$amount, total=$totalAmount")

        try {
            val customerRef = findOrCreateCustomerRef(
                realmId = realmId,
                displayName = customerName,
                email = customerEmail
            )

            val itemResponse = getOrCreateFishingTripItem(realmId)
            val itemRef = QuickBooksReference(value = itemResponse.id, name = itemResponse.name)

            // 1) Invoice for the full tax-inclusive total — one line, no discount/deposit hacks.
            val invoice = createInvoiceForFullAmount(
                realmId = realmId,
                customerRef = customerRef,
                tripItemRef = itemRef,
                totalAmount = totalAmount,
                description = description,
                bookingDate = bookingDate,
                billAddr = billAddr,
                billEmail = billEmail ?: customerEmail
            )

            // 2) Record the deposit as a Payment linked to the invoice. Invoice balance becomes total - deposit naturally.
            // Best-effort: if this fails, the invoice still exists and a human can apply the payment manually.
            try {
                applyDepositPaymentToInvoice(
                    realmId = realmId,
                    customerRef = customerRef,
                    invoiceId = invoice.id,
                    depositAmount = amount,
                    paymentRefNum = paymentId,
                    paymentDate = bookingDate
                )
            } catch (e: Exception) {
                logger.error(
                    "Invoice ${invoice.id} created but Payment record failed for charge $paymentId. " +
                        "Apply payment manually in QuickBooks. Error: ${e.message}", e
                )
            }

            return invoice
        } catch (e: Exception) {
            logger.error("Failed to record booking in QB: ${e.message}", e)
            throw RuntimeException("Failed to create invoice: ${e.message}")
        }
    }

    private suspend fun createInvoiceForFullAmount(
        realmId: String,
        customerRef: QuickBooksReference,
        tripItemRef: QuickBooksReference,
        totalAmount: Double,
        description: String,
        bookingDate: String? = null,
        billAddr: QuickBooksAccountingAddress? = null,
        billEmail: String? = null
    ): QuickBooksInvoiceResponse {
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")

        val tripLine = QuickBooksInvoiceLine(
            amount = totalAmount,
            detailType = "SalesItemLineDetail",
            salesItemLineDetail = QuickBooksSalesItemLineDetail(
                itemRef = tripItemRef,
                unitPrice = totalAmount,
                qty = 1,
                // "TAX" routes through QB Automated Sales Tax — rate determined by customer billing address.
                taxCodeRef = QuickBooksReference(value = "TAX")
            ),
            description = description
        )

        val invoice = QuickBooksInvoice(
            customerRef = customerRef,
            line = listOf(tripLine),
            txnDate = bookingDate,
            dueDate = bookingDate,
            privateNote = "Tax-inclusive total: $${"%.2f".format(totalAmount)}. Deposit applied via separate Payment record.",
            customerMemo = QuickBooksMemo(
                value = "Thank you for your booking. The remaining balance is due on the date of your trip."
            ),
            billAddr = billAddr,
            billEmail = billEmail?.let { QuickBooksEmailAddress(it) },
            // Tells QB the line Amount already includes tax — QB bifurcates internally so reports show
            // pre-tax revenue + tax separately. Replaces the prior discount-equals-tax workaround.
            globalTaxCalculation = "TaxInclusive"
        )

        return try {
            val response = webClient.post()
                .uri("${getAccountingBaseUrl()}/v3/company/$realmId/invoice")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(invoice)
                .retrieve()
                .bodyToMono(QuickBooksInvoiceWrapper::class.java)
                .awaitSingle()

            logger.info("Created invoice: ID=${response.invoice.id}, Total=${response.invoice.totalAmt}, Balance=${response.invoice.balance}")
            response.invoice
        } catch (e: WebClientResponseException) {
            logger.error("Failed to create invoice: ${e.responseBodyAsString}")
            throw RuntimeException("Invoice creation failed: ${e.message}")
        }
    }

    private suspend fun applyDepositPaymentToInvoice(
        realmId: String,
        customerRef: QuickBooksReference,
        invoiceId: String,
        depositAmount: Double,
        paymentRefNum: String,
        paymentDate: String? = null
    ): QuickBooksPaymentResponse {
        val accessToken = quickBooksOAuthService.getValidAccessToken(realmId)
            ?: throw RuntimeException("No valid access token found for realm: $realmId")

        val payment = QuickBooksPayment(
            customerRef = customerRef,
            totalAmt = depositAmount,
            privateNote = "Deposit applied to invoice $invoiceId. QuickBooks Payments charge: $paymentRefNum",
            paymentRefNum = paymentRefNum,
            txnDate = paymentDate,
            line = listOf(
                QuickBooksPaymentLine(
                    amount = depositAmount,
                    linkedTxn = listOf(QuickBooksLinkedTxn(txnId = invoiceId, txnType = "Invoice"))
                )
            )
        )

        return try {
            val response = webClient.post()
                .uri("${getAccountingBaseUrl()}/v3/company/$realmId/payment")
                .header(HttpHeaders.AUTHORIZATION, "Bearer $accessToken")
                .header(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(payment)
                .retrieve()
                .bodyToMono(QuickBooksPaymentWrapper::class.java)
                .awaitSingle()

            logger.info("Applied Payment ${response.payment.id} of $depositAmount to invoice $invoiceId")
            response.payment
        } catch (e: WebClientResponseException) {
            logger.error("Failed to apply Payment to invoice $invoiceId: ${e.responseBodyAsString}")
            throw RuntimeException("Payment record failed: ${e.message}")
        }
    }
}
