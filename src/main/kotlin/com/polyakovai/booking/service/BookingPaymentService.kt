package com.polyakovai.payments.service

import com.polyakovai.payments.model.BookingPayment
import com.polyakovai.payments.model.enums.BookingRegistrationStatus
import com.polyakovai.payments.model.enums.BookingPaymentStatus
import com.polyakovai.payments.repository.BookingRegistrationRepository
import com.polyakovai.payments.repository.BookingPaymentRepository
import com.polyakovai.payments.service.provider.PaymentProvider
import org.springframework.stereotype.Service

@Service
class BookingPaymentService(
    private val bookingRegistrationRepository: BookingRegistrationRepository,
    private val bookingPaymentRepository: BookingPaymentRepository,
    private val providers: Map<String, PaymentProvider>
) {
    fun pay(token: String): BookingPayment {
        val booking = bookingRegistrationRepository.findByToken(token)
            ?: throw RuntimeException("BookingRegistration not found")

        val provider = providers.keys.random()
        val status = providers[provider]!!.pay()

        val bookingPayment = bookingPaymentRepository.save(
            BookingPayment(bookingId = booking.id!!, provider = provider, status = status)
        )

        if (status == BookingPaymentStatus.SUCCESS) {
            booking.status = BookingRegistrationStatus.PAID
            bookingRegistrationRepository.save(booking)
        }
        return bookingPayment
    }
}