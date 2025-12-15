package com.polyakovai.booking.controller

import com.polyakovai.booking.model.BookingPayment
import com.polyakovai.booking.model.BookingRegistration
import com.polyakovai.booking.repository.BookingPaymentRepository
import com.polyakovai.booking.repository.BookingRegistrationRepository
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ADMIN')")
class AdminController(
    private val bookingRegistrationRepository: BookingRegistrationRepository,
    private val bookingPaymentRepository: BookingPaymentRepository
) {
    private val logger = org.slf4j.LoggerFactory.getLogger(this.javaClass)

    @GetMapping("/bookingRegistrations")
    fun getAllBookingRegistrationsForAdmin(): List<BookingRegistration> {
        logger.debug("Получение списка бронирований")
        return bookingRegistrationRepository.findAll()
    }

    @GetMapping("/bookingPayments")
    fun getAllBookingPaymentsForAdmin(): List<BookingPayment> {
        logger.debug("Получение списка оплат")
        return bookingPaymentRepository.findAll()
    }
}