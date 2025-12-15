package com.polyakovai.payments.service.provider

import com.polyakovai.payments.model.enums.BookingPaymentStatus

interface PaymentProvider {
    fun pay(): BookingPaymentStatus
}