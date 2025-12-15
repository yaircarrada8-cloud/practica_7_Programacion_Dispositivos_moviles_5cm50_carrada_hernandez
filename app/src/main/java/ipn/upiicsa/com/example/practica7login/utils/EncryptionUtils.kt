package ipn.upiicsa.com.example.practica7login.utils

import java.security.MessageDigest
import java.util.Base64

object EncryptionUtils {

    // Función que aplica SHA-512 y luego Base64, cumpliendo la tarea.
    fun hashPassword(password: String): String {
        try {
            // 1. Sacar el SHA-512 de la cadena de entrada
            val digest = MessageDigest.getInstance("SHA-512")
            val hashBytes = digest.digest(password.toByteArray(Charsets.UTF_8))

            // 2. Codificar la salida del SHA-512 en Base64
            return Base64.getEncoder().encodeToString(hashBytes)
        } catch (e: Exception) {
            e.printStackTrace()
            return ""
        }
    }
}