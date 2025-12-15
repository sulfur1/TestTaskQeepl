package com.polyakovai.payments.scheduler

import com.polyakovai.payments.model.enums.BookingPaymentStatus
import com.polyakovai.payments.repository.BookingPaymentRepository
import com.polyakovai.payments.service.provider.PaymentProvider
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
@EnableScheduling
class BookingPaymentStatusScheduler(
    private val bookingPaymentRepository: BookingPaymentRepository,
    private val providers: Map<String, PaymentProvider>
) {

    @Scheduled(fixedDelay = 300000, initialDelay = 10000)
    fun check() {
        bookingPaymentRepository.findByStatus(BookingPaymentStatus.PENDING).forEach {
            it.status = providers[it.provider]!!.pay()
            bookingPaymentRepository.save(it)
        }
    }
}