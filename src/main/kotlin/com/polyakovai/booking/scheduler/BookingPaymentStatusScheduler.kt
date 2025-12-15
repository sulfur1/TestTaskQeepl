package com.polyakovai.booking.scheduler

import com.polyakovai.booking.model.enums.BookingPaymentStatus
import com.polyakovai.booking.model.enums.BookingRegistrationStatus
import com.polyakovai.booking.repository.BookingPaymentRepository
import com.polyakovai.booking.repository.BookingRegistrationRepository
import com.polyakovai.booking.service.provider.PaymentProvider
import org.springframework.scheduling.annotation.EnableScheduling
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component

@Component
@EnableScheduling
class BookingPaymentStatusScheduler(
    private val bookingRegistrationRepository: BookingRegistrationRepository,
    private val bookingPaymentRepository: BookingPaymentRepository,
    private val providers: Map<String, PaymentProvider>
) {

    private val logger = org.slf4j.LoggerFactory.getLogger(this.javaClass)

    /**
     * MVP для тестового задания
     * Проверяет статусы платежей каждые 5 минут.
     * Проверка выполняется синхронно, для большого количества платежей необходимо использовать потоки
     * Работает только для одного инстанса приложения (пода)
     * Для нескольких экземпляров приложения (подов) нужна синхронизация
     */
    @Scheduled(fixedDelay = 300000, initialDelay = 10000)
    fun checkPaymentStatuses() {
        logger.debug("Запущена периодическая проверка статусов платежей")
        bookingPaymentRepository
            .findByStatusIn(setOf(BookingPaymentStatus.PENDING, BookingPaymentStatus.FAILED))
            .forEach { payment ->

                val booking = bookingRegistrationRepository.findById(payment.bookingId)
                    .orElse(null)

                if (booking == null) {
                    logger.warn(
                        "Платёж {} ссылается на несуществующую бронь {}",
                        payment.id, payment.bookingId
                    )
                    return;
                }


                when (booking.status) {
                    BookingRegistrationStatus.CANCELED -> {
                        logger.debug(
                            "Бронь {} отменена — помечаем платёж {} как CANCELED",
                            booking.id, payment.id
                        )
                        bookingPaymentRepository.delete(payment)
                    }

                    BookingRegistrationStatus.PAID -> {
                        logger.debug(
                            "Бронь {} уже оплачена — пропускаем платёж {}",
                            booking.id, payment.id
                        )
                    }

                    BookingRegistrationStatus.NEW -> {
                        logger.debug(
                            "Проверяем статус платежа {} для брони {}",
                            payment.id, booking.id
                        )

                        payment.status =
                            providers.getValue(payment.provider).pay(payment.cvv)

                        bookingPaymentRepository.save(payment)

                        if (payment.status == BookingPaymentStatus.SUCCESS) {
                            logger.debug(
                                "Платёж {} успешен — помечаем бронь {} как PAID",
                                payment.id, booking.id
                            )
                            booking.status = BookingRegistrationStatus.PAID
                            bookingRegistrationRepository.save(booking)
                        }
                    }
                }
            }
    }
}