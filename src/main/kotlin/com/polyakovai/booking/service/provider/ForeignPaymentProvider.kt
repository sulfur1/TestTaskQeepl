package com.polyakovai.booking.service.provider

import com.polyakovai.booking.model.enums.BookingPaymentStatus
import org.springframework.stereotype.Component

@Component("FOREIGN_PAYMENT_PROVIDER")
class ForeignPaymentProvider: PaymentProvider {
    private val logger = org.slf4j.LoggerFactory.getLogger(this.javaClass)

    override fun pay(cvv: String): BookingPaymentStatus {
        logger.debug("FOREIGN_PAYMENT_PROVIDER: получен запрос на оплату")
        Thread.sleep(5000)
        return listOf(
            BookingPaymentStatus.PENDING,
            BookingPaymentStatus.SUCCESS,
            BookingPaymentStatus.FAILED
        ).random()
    }
}