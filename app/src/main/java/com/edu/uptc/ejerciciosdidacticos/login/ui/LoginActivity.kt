package com.edu.uptc.ejerciciosdidacticos.login.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.IntroActivity
import com.edu.uptc.ejerciciosdidacticos.R
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityLoginBinding
import com.edu.uptc.ejerciciosdidacticos.login.data.UserDTO
import com.edu.uptc.ejerciciosdidacticos.login.data.UserDatabaseHelper

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var db: UserDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityLoginBinding.inflate(layoutInflater)
        this.db = UserDatabaseHelper(this)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Botón de Login
        this.binding.buttonLogin.setOnClickListener {
            handleLogin()
        }

        // Texto "Olvidó su contraseña"
        this.binding.lblForgotPassword.setOnClickListener {
            Toast.makeText(this, "Función en desarrollo...", Toast.LENGTH_SHORT).show()
        }

        // Texto "Registrarse" - Navega al formulario de registro
        this.binding.lblRegister.setOnClickListener {
            val intent = Intent(this, com.edu.uptc.ejerciciosdidacticos.FormUserActivity::class.java).apply {
                putExtra("action_type", "CREATE")
            }
            startActivity(intent)
        }
    }

    private fun handleLogin() {
        val username = this.binding.inputUserName.text.toString().trim()
        val password = this.binding.inputPassword.text.toString().trim()

        // Validar campos vacíos
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "¡Por favor ingrese usuario y contraseña!",
                Toast.LENGTH_SHORT).show()
            return
        }

        val userInput = UserDTO(0, username, password)

        if(this.db.validateUser(userInput)){
            Toast.makeText(this, "¡Login exitoso! Bienvenido $username",
                Toast.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish() // Cerrar LoginActivity para que no se pueda volver atrás
        }else{
            Toast.makeText(this, "¡Usuario o contraseña incorrectos!",
                Toast.LENGTH_SHORT).show()
            // Limpiar campo de contraseña
            this.binding.inputPassword.setText("")
        }
    }

    override fun onBackPressed() {
        // Al presionar back, regresar a la IntroActivity
        val intent = Intent(this, IntroActivity::class.java)
        startActivity(intent)
        finish()
    }
}