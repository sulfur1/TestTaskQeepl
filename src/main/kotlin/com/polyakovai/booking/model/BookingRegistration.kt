package com.polyakovai.payments.model

import com.polyakovai.payments.model.enums.BookingRegistrationStatus
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("bookings")
class BookingRegistration(
    @Id
    val id: String? = null,
    val userName: String,
    val token: String,
    var status: BookingRegistrationStatus = BookingRegistrationStatus.NEW
)