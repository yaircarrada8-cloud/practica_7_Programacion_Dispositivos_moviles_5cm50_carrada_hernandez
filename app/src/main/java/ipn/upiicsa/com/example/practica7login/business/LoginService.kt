package ipn.upiicsa.com.example.practica7login.business

import ipn.upiicsa.com.example.practica7login.dao.UserDao
import ipn.upiicsa.com.example.practica7login.utils.EncryptionUtils

class LoginService {

    private val userDao = UserDao()

    // Lógica central: Recibe el texto, encripta, y consulta al DAO.
    fun login(user: String, passwordRaw: String): Boolean {

        // La verificación de la contraseña se hace en esta capa (Negocio)
        val hashedPassword = EncryptionUtils.hashPassword(passwordRaw)

        // Consulta a la capa DAO
        return userDao.validateCredentials(user, hashedPassword)
    }
}