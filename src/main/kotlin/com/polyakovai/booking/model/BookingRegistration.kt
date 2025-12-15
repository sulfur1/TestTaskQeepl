package com.polyakovai.booking.model

import com.polyakovai.booking.model.enums.BookingRegistrationStatus
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("booking_registrations")
class BookingRegistration(
    @Id
    val id: String? = null,
    val userName: String,
    val token: String,
    var status: BookingRegistrationStatus = BookingRegistrationStatus.NEW
)