package com.polyakovai.payments.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document


@Document("users")
class User(
    @Id
    val id: String? = null,
    val username: String,
    val password: String,
    val role: String
)