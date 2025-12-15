package com.polyakovai.payments.controller

import com.polyakovai.payments.service.BookingRegistrationService
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/bookings")
class BookingRegistrationController(private val service: BookingRegistrationService) {

    @PostMapping
    fun create(@AuthenticationPrincipal userId: String) = service.create(userId)
}