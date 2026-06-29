package org.jurassic.server.service

import java.util.*
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec
import java.util.Base64

class TokenEncryptionService(
    key: ByteArray = "JurassicJewels2024SecretKey32Bye".toByteArray()
) {
    private val secretKey = SecretKeySpec(key, "AES")
    private val iv = IvParameterSpec(ByteArray(16)) // fixed IV for simplicity (can randomize + store if stronger security needed)

    fun encrypt(value: String): String {
        val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, iv)
        val encrypted = cipher.doFinal(value.toByteArray(Charsets.UTF_8))
        return Base64.getEncoder().encodeToString(encrypted)
    }

    fun decrypt(encrypted: String): String {
        val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
        cipher.init(Cipher.DECRYPT_MODE, secretKey, iv)
        val decoded = Base64.getDecoder().decode(encrypted)
        val original = cipher.doFinal(decoded)
        return String(original, Charsets.UTF_8)
    }
}
