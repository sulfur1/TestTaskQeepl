package com.polyakovai.booking.service.provider

import com.polyakovai.booking.model.enums.BookingPaymentStatus

interface PaymentProvider {
    fun pay(cvv: String): BookingPaymentStatus
}