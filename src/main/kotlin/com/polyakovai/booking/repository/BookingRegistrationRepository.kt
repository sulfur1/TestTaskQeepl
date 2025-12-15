package com.polyakovai.payments.repository

import com.polyakovai.payments.model.BookingRegistration
import org.springframework.data.mongodb.repository.MongoRepository

interface BookingRegistrationRepository: MongoRepository<BookingRegistration, String> {
    fun findByToken(token: String): BookingRegistration?
}