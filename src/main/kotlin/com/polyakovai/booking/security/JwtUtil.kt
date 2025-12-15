package com.polyakovai.payments.security

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Component
import java.util.Date
import javax.crypto.SecretKey

@Component
class JwtUtil {
    private val secretKey: SecretKey = Keys.hmacShaKeyFor(
        "01234567890123456789012345678901".toByteArray()
    )

    fun generate(username: String, role: String): String =
        Jwts.builder()
            .setSubject(username)
            .claim("role", role)
            .setIssuedAt(Date())
            .setExpiration(Date(System.currentTimeMillis() + 3600000))
            .signWith(secretKey, SignatureAlgorithm.HS256)
            .compact()

    fun validate(token: String): Boolean {
        return try {
            Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token)
            true
        } catch (e: Exception) {
            false
        }
    }

    fun getUserId(token: String): String =
        Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token).body.subject

    fun getRole(token: String): String =
        Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token).body["role"] as String
}