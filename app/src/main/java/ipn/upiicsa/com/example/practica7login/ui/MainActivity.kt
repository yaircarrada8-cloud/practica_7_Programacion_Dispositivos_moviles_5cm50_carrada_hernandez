package ipn.upiicsa.com.example.practica7login.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import ipn.upiicsa.com.example.practica7login.R
import ipn.upiicsa.com.example.practica7login.business.LoginService

class MainActivity : AppCompatActivity() {

    // Instancia de la capa de negocio
    private val loginService = LoginService()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a la vista
        val etUser = findViewById<EditText>(R.id.etUser)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val user = etUser.text.toString()
            val password = etPassword.text.toString()

            if (user.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Por favor llena los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Delegamos la lógica de autenticación a la capa de negocio
            val isValid = loginService.login(user, password)

            if (isValid) {
                Toast.makeText(this, "Bienvenido $user", Toast.LENGTH_LONG).show()
            } else {
                // Aquí usamos LENGTH_LONG para que el mensaje sea visible.
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show()
            }
        }
    }
}