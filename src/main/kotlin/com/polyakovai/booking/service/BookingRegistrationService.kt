package com.polyakovai.payments.service

import com.polyakovai.payments.model.BookingRegistration
import com.polyakovai.payments.repository.BookingRegistrationRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class BookingRegistrationService(private val repository: BookingRegistrationRepository) {
    fun create(userId: String): BookingRegistration =
        repository.save(
            BookingRegistration(
                userName = userId,
                token = UUID.randomUUID().toString()
            )
        )
}