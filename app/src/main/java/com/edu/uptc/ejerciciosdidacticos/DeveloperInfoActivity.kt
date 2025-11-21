package com.edu.uptc.ejerciciosdidacticos

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityDeveloperInfoBinding

class DeveloperInfoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDeveloperInfoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        this.binding = ActivityDeveloperInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupClickListeners()
        setupAnimation()
    }

    private fun setupClickListeners() {
        // Botón Volver
        binding.buttonBack.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Botón Contactar
        binding.buttonContact.setOnClickListener {
            sendEmail()
        }

        // Botón GitHub
        binding.buttonGitHub.setOnClickListener {
            openGitHub()
        }

        // Botón LinkedIn
        binding.buttonLinkedIn.setOnClickListener {
            openLinkedIn()
        }
    }

    private fun setupAnimation() {
        // Animación simple del avatar (puedes agregar más animaciones si quieres)
        binding.avatarImage.alpha = 0f
        binding.avatarImage.animate()
            .alpha(1f)
            .setDuration(1000)
            .start()

        // Animación escalada del card principal
        binding.mainCard.scaleX = 0.8f
        binding.mainCard.scaleY = 0.8f
        binding.mainCard.animate()
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(600)
            .start()
    }

    private fun sendEmail() {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("Holguin:brayan.holguin02@uptc.edu.co")
                putExtra(Intent.EXTRA_SUBJECT, "Consulta sobre la aplicación Ejercicios Didácticos")
                putExtra(Intent.EXTRA_TEXT, "Hola Brayan,\n\nMe contacto desde la aplicación movil de bicicletas...")
            }
            startActivity(Intent.createChooser(intent, "Enviar correo"))
        } catch (e: Exception) {
            Toast.makeText(this, "No hay aplicación de correo disponible", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openGitHub() {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/HolguinnB"))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openLinkedIn() {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/brayanholguin31?igsh=aGRmNWJhdDFrMHJq"))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onBackPressed() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }
}