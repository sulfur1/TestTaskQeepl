package com.polyakovai.payments.model

import com.polyakovai.payments.model.enums.BookingPaymentStatus
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("payments")
class BookingPayment(
    @Id
    val id: String? = null,
    val bookingId: String,
    val provider: String,
    var status: BookingPaymentStatus = BookingPaymentStatus.PENDING
)