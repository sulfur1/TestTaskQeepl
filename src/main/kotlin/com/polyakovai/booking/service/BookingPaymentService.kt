package com.polyakovai.booking.service

import com.polyakovai.booking.exception.BookingPaymentNotFoundException
import com.polyakovai.booking.exception.BookingRegistrationNotFoundException
import com.polyakovai.booking.exception.ValidationException
import com.polyakovai.booking.model.BookingPayment
import com.polyakovai.booking.model.enums.BookingPaymentStatus
import com.polyakovai.booking.model.enums.BookingRegistrationStatus
import com.polyakovai.booking.repository.BookingPaymentRepository
import com.polyakovai.booking.repository.BookingRegistrationRepository
import com.polyakovai.booking.service.provider.PaymentProvider
import org.springframework.stereotype.Service

@Service
class BookingPaymentService(
    private val bookingRegistrationRepository: BookingRegistrationRepository,
    private val bookingPaymentRepository: BookingPaymentRepository,
    private val providers: Map<String, PaymentProvider>
) {
    private val logger = org.slf4j.LoggerFactory.getLogger(this.javaClass)

    fun pay(token: String, cvv: String): BookingPayment {
        val bookingRegistration = bookingRegistrationRepository.findByToken(token)
            ?: throw BookingRegistrationNotFoundException("Бронь не найдена")

        logger.debug("Проверяем статус бронирования: {}", bookingRegistration.id)
        if (BookingRegistrationStatus.CANCELED == bookingRegistration.status) {
            throw ValidationException("Нельзя произвести оплату, так как бронирование: ${bookingRegistration.id} отменено")
        }

        val provider = providers.keys.random()
        val status = providers.getValue(provider).pay(cvv)

        logger.debug("Платежный провайдер: {}, статус оплаты: {}", provider, status)

        val bookingPayment = bookingPaymentRepository.save(
            BookingPayment(bookingId = bookingRegistration.id!!, provider = provider, cvv = cvv, status = status)
        )

        if (status == BookingPaymentStatus.SUCCESS) {
            logger.debug("Бронь: {} успешно оплачена", bookingRegistration.id)
            bookingRegistration.status = BookingRegistrationStatus.PAID
            bookingRegistrationRepository.save(bookingRegistration)
        }
        return bookingPayment
    }

    fun getByBookingId(bookingId: String): BookingPayment {
        return bookingPaymentRepository.findByBookingId(bookingId)
            ?: throw BookingPaymentNotFoundException(String.format("Оплата для брони %s не найдена", bookingId))
    }
}