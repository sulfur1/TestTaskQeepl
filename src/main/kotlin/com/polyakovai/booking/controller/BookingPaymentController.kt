package com.polyakovai.booking.controller

import com.polyakovai.booking.service.BookingPaymentService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/bookingPayments")
class BookingPaymentController(private val service: BookingPaymentService) {

    @PostMapping
    fun pay(@RequestParam token: String, @RequestParam cvv: String) = service.pay(token, cvv)

    @GetMapping
    fun getPaymentByBookingId(@RequestParam bookingId: String) = service.getByBookingId(bookingId)
}