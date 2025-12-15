package com.polyakovai.payments.controller

import com.polyakovai.payments.repository.BookingRegistrationRepository
import com.polyakovai.payments.repository.BookingPaymentRepository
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
    @GetMapping("/bookings")
    fun bookings() = bookingRegistrationRepository.findAll()

    @GetMapping("/payments")
    fun payments() = bookingPaymentRepository.findAll()
}