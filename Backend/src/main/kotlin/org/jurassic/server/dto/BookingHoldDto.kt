package org.jurassic.server.dto

import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import java.time.LocalDate

data class CreateHoldRequest(
    @field:NotNull(message = "Selected date is required")
    val selectedDate: LocalDate,

    @field:NotNull(message = "Number of guests is required")
    @field:Min(1)
    @field:Max(4)
    val numberOfGuests: Int
)

data class CreateHoldResponse(
    val holdId: Long,
    val expiresAt: String,
    val holdDurationMinutes: Int
)

data class HoldStatusResponse(
    val holdId: Long,
    val status: String,
    val expiresAt: String?
)


