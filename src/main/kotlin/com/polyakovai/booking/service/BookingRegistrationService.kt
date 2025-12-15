package com.polyakovai.booking.service

import com.polyakovai.booking.exception.BookingRegistrationNotFoundException
import com.polyakovai.booking.exception.ValidationException
import com.polyakovai.booking.model.BookingRegistration
import com.polyakovai.booking.model.enums.BookingRegistrationStatus
import com.polyakovai.booking.repository.BookingRegistrationRepository
import org.springframework.stereotype.Service
import java.util.*

@Service
class BookingRegistrationService(private val bookingRegistrationRepository: BookingRegistrationRepository) {
    private val logger = org.slf4j.LoggerFactory.getLogger(this.javaClass)

    fun create(userName: String): BookingRegistration {
        logger.debug("Регистрируем бронирование для пользователя: {}", userName)
        return bookingRegistrationRepository.save(
            BookingRegistration(
                userName = userName,
                token = UUID.randomUUID().toString()
            )
        )
    }

    fun cancel(token: String): BookingRegistration {
        val booking = bookingRegistrationRepository.findByToken(token)
            ?: throw BookingRegistrationNotFoundException("Бронирование не найдено")

        logger.debug("Проверяем статус бронирования: {}", booking.id)
        if (setOf(BookingRegistrationStatus.CANCELED, BookingRegistrationStatus.PAID).contains(booking.status)) {
            throw ValidationException("Бронирование: ${booking.id} нельзя отменить, так как находится в статусе: ${booking.status.name}")
        }
        logger.debug("Отменяем бронирование для пользователя: {}", booking.userName)
        val resultCancel = bookingRegistrationRepository.cancelAtomically(token)
        if (resultCancel == 0) {
            throw ValidationException("Для бронирования: ${booking.id} изменился статус")
        }
        return bookingRegistrationRepository.findByToken(token)
            ?: throw BookingRegistrationNotFoundException("Бронирование не найдено")
    }

    fun getByToken(token: String): BookingRegistration {
        return bookingRegistrationRepository.findByToken(token) ?: throw BookingRegistrationNotFoundException("Бронирование не найдено")
    }

    fun getAllByUserName(userName: String): List<BookingRegistration> {
        logger.debug("Получаем все бронирования для пользователя: {}", userName)
        return bookingRegistrationRepository.findAllByUserName(userName)
    }
}