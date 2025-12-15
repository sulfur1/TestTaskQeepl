package com.polyakovai.payments.service.provider

import com.polyakovai.payments.model.enums.BookingPaymentStatus
import org.springframework.stereotype.Component

@Component("FOREIGN_PAYMENT_PROVIDER")
class ForeignPaymentProvider: PaymentProvider {
    override fun pay(): BookingPaymentStatus {
        Thread.sleep(5000)
        return listOf(
            BookingPaymentStatus.PENDING,
            BookingPaymentStatus.SUCCESS,
            BookingPaymentStatus.FAILED
        ).random()
    }
}