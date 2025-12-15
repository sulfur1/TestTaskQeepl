package com.polyakovai.booking.service.provider

import com.polyakovai.booking.model.enums.BookingPaymentStatus
import org.springframework.stereotype.Component

@Component("RUS_PAYMENT_PROVIDER")
class RussianPaymentProvider: PaymentProvider {
    private val logger = org.slf4j.LoggerFactory.getLogger(this.javaClass)

    override fun pay(cvv: String): BookingPaymentStatus {
        logger.debug("RUS_PAYMENT_PROVIDER: получен запрос на оплату")
        return listOf(
            BookingPaymentStatus.PENDING,
            BookingPaymentStatus.SUCCESS,
            BookingPaymentStatus.FAILED
        ).random()
    }

}