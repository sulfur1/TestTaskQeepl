package com.polyakovai.booking.controller

import com.polyakovai.booking.exception.UnauthorizedException
import com.polyakovai.booking.repository.UserRepository
import com.polyakovai.booking.security.JwtUtil
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val userRepository: UserRepository,
    private val jwtUtil: JwtUtil
) {

    @PostMapping("/login")
    fun login(
        @RequestParam username: String,
        @RequestParam password: String
    ): String {

        val user = userRepository.findByUsername(username)
            ?: throw UnauthorizedException()

        if (user.password != password) {
            throw UnauthorizedException()
        }

        return jwtUtil.generate(user.username, user.role)
    }
}