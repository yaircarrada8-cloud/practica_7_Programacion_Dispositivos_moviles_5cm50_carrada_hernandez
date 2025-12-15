package ipn.upiicsa.com.example.practica7login.dao

import ipn.upiicsa.com.example.practica7login.utils.EncryptionUtils

class UserDao {

    // Simulación de base de datos con usuarios ya hasheados
    private val mockUsers = mapOf(
        "admin" to EncryptionUtils.hashPassword("admin123"),
        "root" to EncryptionUtils.hashPassword("r00t."),
        "administrator" to EncryptionUtils.hashPassword("prueba123")
    )

    // Método que verifica si el hash de la contraseña coincide con el almacenado.
    fun validateCredentials(username: String, passwordHash: String): Boolean {
        // Busca si el usuario existe y compara el hash
        val storedHash = mockUsers[username]
        return storedHash == passwordHash
    }
}