package com.polyakovai.payments.service.provider

import com.polyakovai.payments.model.enums.BookingPaymentStatus
import org.springframework.stereotype.Component

@Component("RUS_PAYMENT_PROVIDER")
class RussianPaymentProvider: PaymentProvider {
    override fun pay(): BookingPaymentStatus {
        return listOf(
            BookingPaymentStatus.PENDING,
            BookingPaymentStatus.SUCCESS,
            BookingPaymentStatus.FAILED
        ).random()
    }

}