package org.jurassic.server.dto

import java.time.LocalDateTime

data class CreateEnquiryRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val country: String,
    val message: String? = null
)

data class EnquiryResponse(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val country: String,
    val message: String?,
    val status: String,
    val adminNotes: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime?,
    val respondedAt: LocalDateTime?
)

data class AdminEnquiryResponse(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val country: String,
    val message: String?,
    val status: String,
    val adminNotes: String?,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime?,
    val respondedAt: LocalDateTime?,
    val fullName: String = "$firstName $lastName"
)

data class UpdateEnquiryStatusRequest(
    val status: String,
    val adminNotes: String? = null
)

data class EnquiryStats(
    val totalEnquiries: Long,
    val newEnquiries: Long,
    val inProgressEnquiries: Long,
    val respondedEnquiries: Long,
    val closedEnquiries: Long,
    val spamEnquiries: Long
)

