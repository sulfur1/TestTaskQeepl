package com.polyakovai.booking.repository

import com.polyakovai.booking.model.BookingRegistration
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.data.mongodb.repository.Query
import org.springframework.data.mongodb.repository.Update

interface BookingRegistrationRepository: MongoRepository<BookingRegistration, String> {
    fun findByToken(token: String): BookingRegistration?
    fun findAllByUserName(userName: String): List<BookingRegistration>

    @Query(
        value = "{ 'token': ?0, 'status': { \$nin: ['CANCELED', 'PAID'] } }"
    )
    @Update("{ '\$set': { 'status': 'CANCELED' } }")
    fun cancelAtomically(token: String): Int
}