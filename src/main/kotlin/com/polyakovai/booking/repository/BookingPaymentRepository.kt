package com.polyakovai.booking.repository

import com.polyakovai.booking.model.BookingPayment
import com.polyakovai.booking.model.enums.BookingPaymentStatus
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.data.mongodb.repository.Query

interface BookingPaymentRepository: MongoRepository<BookingPayment, String> {
    @Query(
        value = "{ 'status': { \$in: ?0 } }"
    )
    fun findByStatusIn(statuses: Set<BookingPaymentStatus>): List<BookingPayment>
    fun findByBookingId(bookingId: String): BookingPayment?
}