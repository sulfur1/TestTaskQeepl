package com.polyakovai.booking.model

import com.polyakovai.booking.model.enums.BookingPaymentStatus
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("booking_payments")
class BookingPayment(
    @Id
    val id: String? = null,
    val bookingId: String,
    val cvv: String,
    val provider: String,
    var status: BookingPaymentStatus = BookingPaymentStatus.PENDING
)