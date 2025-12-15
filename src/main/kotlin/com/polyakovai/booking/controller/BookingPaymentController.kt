package com.polyakovai.payments.controller

import com.polyakovai.payments.service.BookingPaymentService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/payments")
class BookingPaymentController(private val service: BookingPaymentService) {

    @PostMapping
    fun pay(@RequestParam token: String) = service.pay(token)
}