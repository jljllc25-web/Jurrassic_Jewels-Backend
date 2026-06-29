package org.jurassic.server.dto

import com.fasterxml.jackson.annotation.JsonProperty

// QuickBooks Accounting API DTOs for Sales Receipt creation

// Minimal payload for creating a customer. QBO expects DisplayName, not Name
data class QuickBooksCustomerCreate(
    @JsonProperty("DisplayName")
    val displayName: String,
    @JsonProperty("PrimaryEmailAddr")
    val primaryEmailAddr: QuickBooksEmailAddress? = null,
    @JsonProperty("PrimaryPhone")
    val primaryPhone: QuickBooksPhoneNumber? = null
)

data class QuickBooksEmailAddress(
    @JsonProperty("Address")
    val address: String
)



data class QuickBooksPhoneNumber(
    @JsonProperty("FreeFormNumber")
    val freeFormNumber: String
)

data class QuickBooksAccountingAddress(
    @JsonProperty("Line1")
    val line1: String? = null,
    @JsonProperty("City")
    val city: String? = null,
    @JsonProperty("CountrySubDivisionCode")
    val countrySubDivisionCode: String? = null,
    @JsonProperty("PostalCode")
    val postalCode: String? = null,
    @JsonProperty("Country")
    val country: String? = null
)

data class QuickBooksItem(
    @JsonProperty("Name")
    val name: String,
    @JsonProperty("Type")
    val type: String = "Service",
    @JsonProperty("IncomeAccountRef")
    val incomeAccountRef: QuickBooksReference? = null
)

data class QuickBooksReference(
    @JsonProperty("value")
    val value: String,
    @JsonProperty("name")
    val name: String? = null
)

data class QuickBooksSalesReceiptLine(
    @JsonProperty("Amount")
    val amount: Double,
    @JsonProperty("DetailType")
    val detailType: String = "SalesItemLineDetail",
    @JsonProperty("SalesItemLineDetail")
    val salesItemLineDetail: QuickBooksSalesItemLineDetail
)

data class QuickBooksSalesItemLineDetail(
    @JsonProperty("ItemRef")
    val itemRef: QuickBooksReference,
    @JsonProperty("UnitPrice")
    val unitPrice: Double,
    @JsonProperty("Qty")
    val qty: Int = 1,
    // Use {"value": "TAX"} to opt the line into QB Online Automated Sales Tax,
    // or a specific tax code id when automated tax is off.
    @JsonProperty("TaxCodeRef")
    val taxCodeRef: QuickBooksReference? = null
)

data class QuickBooksSalesReceipt(
    @JsonProperty("CustomerRef")
    val customerRef: QuickBooksReference,
    @JsonProperty("Line")
    val line: List<QuickBooksSalesReceiptLine>,
    @JsonProperty("TotalAmt")
    val totalAmt: Double,
    @JsonProperty("PaymentRefNum")
    val paymentRefNum: String? = null,
    @JsonProperty("PaymentMethodRef")
    val paymentMethodRef: QuickBooksReference? = null,
    @JsonProperty("PrivateNote")
    val privateNote: String? = null
)

// Invoice DTOs for partial payments
data class QuickBooksInvoice(
    @JsonProperty("CustomerRef")
    val customerRef: QuickBooksReference,
    @JsonProperty("Line")
    val line: List<QuickBooksInvoiceLine>,
    @JsonProperty("DocNumber")
    val docNumber: String? = null,
    @JsonProperty("TxnDate")
    val txnDate: String? = null,
    @JsonProperty("DueDate")
    val dueDate: String? = null,
    @JsonProperty("PrivateNote")
    val privateNote: String? = null,
    @JsonProperty("BillEmail")
    val billEmail: QuickBooksEmailAddress? = null,
    @JsonProperty("BillAddr")
    val billAddr: QuickBooksAccountingAddress? = null,
    @JsonProperty("CustomerMemo")
    val customerMemo: QuickBooksMemo? = null,
    // "TaxInclusive" tells QB the Line.Amount already includes tax — QB bifurcates internally.
    // Required for tax-inclusive pricing (FL DeSoto county 7.5% on $1500/$2500).
    @JsonProperty("GlobalTaxCalculation")
    val globalTaxCalculation: String? = null
)

data class QuickBooksInvoiceLine(
    @JsonProperty("Amount")
    val amount: Double,
    @JsonProperty("DetailType")
    val detailType: String = "SalesItemLineDetail",
    @JsonProperty("SalesItemLineDetail")
    val salesItemLineDetail: QuickBooksSalesItemLineDetail,
    @JsonProperty("Description")
    val description: String? = null
)

data class QuickBooksCreateRequest<T>(
    @JsonProperty("object")
    val obj: T
)

data class QuickBooksCreateResponse<T>(
    @JsonProperty("QueryResponse")
    val queryResponse: QuickBooksQueryResponse<T>? = null,
    @JsonProperty("time")
    val time: String? = null
)

data class QuickBooksQueryResponse<T>(
    @JsonProperty("maxResults")
    val maxResults: Int? = null,
    @JsonProperty("startPosition")
    val startPosition: Int? = null,
    @JsonProperty("Customer")
    val customer: List<T>? = null,
    @JsonProperty("Item")
    val item: List<T>? = null,
    @JsonProperty("SalesReceipt")
    val salesReceipt: List<T>? = null
)

// Response types for created entities
data class QuickBooksCustomerResponse(
    @JsonProperty("Id")
    val id: String,
    @JsonProperty("DisplayName")
    val displayName: String,
    @JsonProperty("SyncToken")
    val syncToken: String,
    @JsonProperty("domain")
    val domain: String,
    @JsonProperty("sparse")
    val sparse: Boolean
)

data class QuickBooksItemResponse(
    @JsonProperty("Id")
    val id: String,
    @JsonProperty("Name")
    val name: String,
    @JsonProperty("SyncToken")
    val syncToken: String,
    @JsonProperty("domain")
    val domain: String,
    @JsonProperty("sparse")
    val sparse: Boolean
)

data class QuickBooksSalesReceiptResponse(
    @JsonProperty("Id")
    val id: String,
    @JsonProperty("DocNumber")
    val docNumber: String,
    @JsonProperty("TotalAmt")
    val totalAmt: Double,
    @JsonProperty("SyncToken")
    val syncToken: String,
    @JsonProperty("domain")
    val domain: String,
    @JsonProperty("sparse")
    val sparse: Boolean
)

data class QuickBooksInvoiceResponse(
    @JsonProperty("Id")
    val id: String,
    @JsonProperty("DocNumber")
    val docNumber: String,
    @JsonProperty("TotalAmt")
    val totalAmt: Double,
    @JsonProperty("Balance")
    val balance: Double,
    @JsonProperty("SyncToken")
    val syncToken: String,
    @JsonProperty("domain")
    val domain: String,
    @JsonProperty("sparse")
    val sparse: Boolean
)

// Wrappers for create responses
data class QuickBooksCustomerWrapper(
    @JsonProperty("Customer")
    val customer: QuickBooksCustomerResponse,
    @JsonProperty("time")
    val time: String? = null
)

data class QuickBooksItemWrapper(
    @JsonProperty("Item")
    val item: QuickBooksItemResponse,
    @JsonProperty("time")
    val time: String? = null
)

data class QuickBooksSalesReceiptWrapper(
    @JsonProperty("SalesReceipt")
    val salesReceipt: QuickBooksSalesReceiptResponse,
    @JsonProperty("time")
    val time: String? = null
)

data class QuickBooksInvoiceWrapper(
    @JsonProperty("Invoice")
    val invoice: QuickBooksInvoiceResponse,
    @JsonProperty("time")
    val time: String? = null
)

data class QuickBooksMemo(
    @JsonProperty("value")
    val value: String
)

// Payment DTOs — used to record a deposit against an existing invoice via QB's Payment entity.
// Replaces the prior "negative deposit line on the invoice" hack.

data class QuickBooksLinkedTxn(
    @JsonProperty("TxnId")
    val txnId: String,
    @JsonProperty("TxnType")
    val txnType: String
)

data class QuickBooksPaymentLine(
    @JsonProperty("Amount")
    val amount: Double,
    @JsonProperty("LinkedTxn")
    val linkedTxn: List<QuickBooksLinkedTxn>
)

data class QuickBooksPayment(
    @JsonProperty("CustomerRef")
    val customerRef: QuickBooksReference,
    @JsonProperty("TotalAmt")
    val totalAmt: Double,
    @JsonProperty("PrivateNote")
    val privateNote: String? = null,
    @JsonProperty("PaymentRefNum")
    val paymentRefNum: String? = null,
    @JsonProperty("TxnDate")
    val txnDate: String? = null,
    @JsonProperty("Line")
    val line: List<QuickBooksPaymentLine>
)

data class QuickBooksPaymentResponse(
    @JsonProperty("Id")
    val id: String,
    @JsonProperty("TotalAmt")
    val totalAmt: Double,
    @JsonProperty("SyncToken")
    val syncToken: String,
    @JsonProperty("domain")
    val domain: String? = null,
    @JsonProperty("sparse")
    val sparse: Boolean = false
)

data class QuickBooksPaymentWrapper(
    @JsonProperty("Payment")
    val payment: QuickBooksPaymentResponse,
    @JsonProperty("time")
    val time: String? = null
)
