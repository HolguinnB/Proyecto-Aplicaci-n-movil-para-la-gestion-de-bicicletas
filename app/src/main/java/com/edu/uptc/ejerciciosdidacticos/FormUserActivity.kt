package com.edu.uptc.ejerciciosdidacticos

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityFormUserBinding
import com.edu.uptc.ejerciciosdidacticos.login.data.UserDTO
import com.edu.uptc.ejerciciosdidacticos.login.data.UserDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.login.ui.LoginActivity
import com.edu.uptc.ejerciciosdidacticos.showuser.ui.ShowUserActivity

class FormUserActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormUserBinding
    private lateinit var bd: UserDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityFormUserBinding.inflate(layoutInflater)
        this.bd = UserDatabaseHelper(this)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        /* Se obtiene el tipo de operación que se va a ejecutar en la operación */
        val operationType = intent.getStringExtra("action_type")
        if(operationType.equals("UPDATE")){
            /* Se obtiene el identificador de user ID recibido por parámetro */
            val userId = intent.getIntExtra("user_id", -1)
            if(userId == -1){
                finish()
            }

            /* Se consulta la información de usuario */
            val user = bd.getUserById(userId)

            /* Se asigna la información a los componentes visuales */
            this.binding.inputUserName.setText(user.username)
            this.binding.inputPassword.setText(user.password)
        }

        setupButtonListeners(operationType)
    }

    private fun setupButtonListeners(operationType: String?) {
        this.binding.buttonBack.setOnClickListener {
            handleBackButton(operationType)
        }

        this.binding.buttonAccept.setOnClickListener {
            handleAcceptButton(operationType)
        }
    }

    private fun handleBackButton(operationType: String?) {
        if(operationType.equals("CREATE")){
            val intent = Intent(this, IntroActivity::class.java)
            startActivity(intent)
            finish()
        }else{
            val intent = Intent(this, ShowUserActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun handleAcceptButton(operationType: String?) {
        if(operationType.equals("CREATE")){
            handleCreateUser()
        }else{
            handleUpdateUser()
        }
    }

    private fun handleCreateUser() {
        val username = this.binding.inputUserName.text.toString().trim()
        val password = this.binding.inputPassword.text.toString().trim()

        // Validar campos vacíos
        if(username.isEmpty() || password.isEmpty()){
            Toast.makeText(this, "¡Por favor complete todos los campos!",
                Toast.LENGTH_SHORT).show()
            return
        }

        val userDTO: UserDTO = UserDTO(0, username, password)

        /* Validar si el usuario existe */
        if(this.bd.validateUser(userDTO)){
            /* El usuario ya existe con esas credenciales, no se agrega */
            Toast.makeText(this, "¡El usuario ya existe en el sistema!",
                Toast.LENGTH_SHORT).show()
        }else{
            /* Se agrega el registro en BD*/
            this.bd.insertUser(userDTO)
            Toast.makeText(this, "¡Usuario registrado exitosamente! Ahora puedes iniciar sesión",
                Toast.LENGTH_LONG).show()

            // Navegar al Login después de crear usuario
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun handleUpdateUser() {
        /* Se obtiene el identificador de user ID recibido por parámetro */
        val userId = intent.getIntExtra("user_id", -1)
        val username = this.binding.inputUserName.text.toString().trim()
        val password = this.binding.inputPassword.text.toString().trim()

        // Validar campos vacíos
        if(username.isEmpty() || password.isEmpty()){
            Toast.makeText(this, "¡Por favor complete todos los campos!",
                Toast.LENGTH_SHORT).show()
            return
        }

        val userDTO = UserDTO(userId, username, password)
        this.bd.updateUser(userDTO)
        Toast.makeText(this, "¡Usuario actualizado exitosamente!",
            Toast.LENGTH_SHORT).show()

        val intent = Intent(this, ShowUserActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        val operationType = intent.getStringExtra("action_type")
        handleBackButton(operationType)
    }
}