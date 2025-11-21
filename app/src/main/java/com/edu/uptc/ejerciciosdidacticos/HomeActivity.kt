package com.edu.uptc.ejerciciosdidacticos

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.edu.uptc.ejerciciosdidacticos.bicicleta.ui.FormBicicletaActivity
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityHomeBinding
import com.edu.uptc.ejerciciosdidacticos.showbicicleta.ui.ShowBicicletaActivity
import com.edu.uptc.ejerciciosdidacticos.showuser.ui.ShowUserActivity
import com.edu.uptc.ejerciciosdidacticos.showventa.ui.ShowVentaActivity
import com.edu.uptc.ejerciciosdidacticos.venta.ui.FormVentaActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(this.binding.root)

        // Usuarios (existente)
        this.binding.idCardShowUsers.setOnClickListener {
            val intent = Intent(this, ShowUserActivity::class.java)
            startActivity(intent)
        }

        this.binding.idCardCreateUsers.setOnClickListener {
            val intent = Intent(this, FormUserActivity::class.java).apply {
                putExtra("action_type", "CREATE")
            }
            startActivity(intent)
        }

        // Bicicletas (Objeto 1)
        this.binding.idCardViewObject1.setOnClickListener {
            val intent = Intent(this, ShowBicicletaActivity::class.java)
            startActivity(intent)
        }

        this.binding.idCardCreateObject1.setOnClickListener {
            val intent = Intent(this, FormBicicletaActivity::class.java).apply {
                putExtra("action_type", "CREATE")
            }
            startActivity(intent)
        }

        // Ventas (Objeto 2)
        this.binding.idCardViewObject2.setOnClickListener {
            val intent = Intent(this, ShowVentaActivity::class.java)
            startActivity(intent)
        }

        this.binding.idCardCreateObject2.setOnClickListener {
            val intent = Intent(this, FormVentaActivity::class.java).apply {
                putExtra("action_type", "CREATE")
            }
            startActivity(intent)
        }

        // Info del Desarrollador
        this.binding.idCardInfoDev.setOnClickListener {
            showDeveloperInfo()
        }

        // Salir de la aplicación
        this.binding.idCardLogOut.setOnClickListener {
            exitApplication()
        }
    }

    private fun showDeveloperInfo() {
        val intent = Intent(this, DeveloperInfoActivity::class.java)
        startActivity(intent)
    }

    private fun exitApplication() {
        // Mostrar mensaje de despedida
        Toast.makeText(this, "¡Hasta pronto!", Toast.LENGTH_SHORT).show()

        // Cerrar todas las actividades y salir de la aplicación
        val intent = Intent(this, IntroActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finishAffinity() // Cierra todas las actividades
    }

    private var backPressedTime = 0L
    override fun onBackPressed() {
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            // Si se presiona back dos veces en 2 segundos, salir
            exitApplication()
        } else {
            Toast.makeText(this, "Presiona de nuevo para salir", Toast.LENGTH_SHORT).show()
        }
        backPressedTime = System.currentTimeMillis()
    }
}