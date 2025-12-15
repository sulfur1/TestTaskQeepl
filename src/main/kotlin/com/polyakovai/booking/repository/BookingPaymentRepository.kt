package com.polyakovai.payments.repository

import com.polyakovai.payments.model.BookingPayment
import com.polyakovai.payments.model.enums.BookingPaymentStatus
import org.springframework.data.mongodb.repository.MongoRepository

interface BookingPaymentRepository: MongoRepository<BookingPayment, String> {
    fun findByStatus(status: BookingPaymentStatus): List<BookingPayment>
}