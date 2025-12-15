package com.polyakovai.booking.controller

import com.polyakovai.booking.exception.BookingPaymentNotFoundException
import com.polyakovai.booking.exception.BookingRegistrationNotFoundException
import com.polyakovai.booking.exception.UnauthorizedException
import com.polyakovai.booking.exception.ValidationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class ApiExceptionHandler {

    @ExceptionHandler(BookingRegistrationNotFoundException::class)
    fun handleBookingRegistrationNotFound(ex: BookingRegistrationNotFoundException): ResponseEntity<Map<String, String>> {
        val body = mapOf(
            "error" to "Booking Registration Not Found",
            "message" to ex.message.orEmpty()
        )
        return ResponseEntity(body, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler(BookingPaymentNotFoundException::class)
    fun handleBookingPaymentNotFound(ex: BookingPaymentNotFoundException): ResponseEntity<Map<String, String>> {
        val body = mapOf(
            "error" to "Booking Payment Not Found",
            "message" to ex.message.orEmpty()
        )
        return ResponseEntity(body, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler(ValidationException::class)
    fun handleValidation(ex: ValidationException): ResponseEntity<Map<String, String>> {
        val body = mapOf(
            "error" to "Validation error",
            "message" to ex.message.orEmpty()
        )
        return ResponseEntity(body, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(UnauthorizedException::class)
    fun handleUnauthorized(): ResponseEntity<Map<String, String>> {
        val body = mapOf(
            "error" to "Unauthorized",
            "message" to "Invalid credentials"
        )
        return ResponseEntity(body, HttpStatus.UNAUTHORIZED)
    }
}