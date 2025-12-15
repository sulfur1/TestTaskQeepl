package com.polyakovai.booking.controller

import com.polyakovai.booking.service.BookingRegistrationService
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/bookingRegistrations")
class BookingRegistrationController(private val service: BookingRegistrationService) {

    @PostMapping
    fun create(@AuthenticationPrincipal userName: String) = service.create(userName)

    @PostMapping("/cancel")
    fun cancel(@RequestParam token: String) = service.cancel(token)

    @GetMapping("/byToken")
    fun getByToken(@RequestParam token: String) = service.getByToken(token)

    @GetMapping
    fun getAllByUserName(@AuthenticationPrincipal userName: String) = service.getAllByUserName(userName)
}