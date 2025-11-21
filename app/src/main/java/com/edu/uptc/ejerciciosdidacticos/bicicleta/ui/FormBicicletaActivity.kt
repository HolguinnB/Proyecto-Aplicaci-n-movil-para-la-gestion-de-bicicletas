package com.edu.uptc.ejerciciosdidacticos.bicicleta.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.bicicleta.data.BicicletaDTO
import com.edu.uptc.ejerciciosdidacticos.bicicleta.data.BicicletaDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityFormBicicletaBinding
import com.edu.uptc.ejerciciosdidacticos.showbicicleta.ui.ShowBicicletaActivity

class FormBicicletaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormBicicletaBinding
    private lateinit var bd: BicicletaDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormBicicletaBinding.inflate(layoutInflater)
        bd = BicicletaDatabaseHelper(this)
        setContentView(binding.root)

        val operationType = intent.getStringExtra("action_type")
        if(operationType.equals("UPDATE")){
            val bikeCode = intent.getStringExtra("bike_code")
            if(bikeCode.isNullOrEmpty()){
                finish()
            }

            val bicicleta = bd.getBicicletaByCode(bikeCode!!)
            binding.inputCode.setText(bicicleta.code)
            binding.inputBrand.setText(bicicleta.brand)
            binding.inputColor.setText(bicicleta.color)
            binding.inputType.setText(bicicleta.type)
            binding.inputModel.setText(bicicleta.model)
            binding.inputPrice.setText(bicicleta.price.toString())
            
            // En modo actualización, el código no se puede editar
            binding.inputCode.isEnabled = false
        }

        binding.buttonBack.setOnClickListener {
            if(operationType.equals("CREATE")){
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
            }else{
                val intent = Intent(this, ShowBicicletaActivity::class.java)
                startActivity(intent)
            }
        }

        binding.buttonAccept.setOnClickListener {
            if(operationType.equals("CREATE")){
                val code = binding.inputCode.text.toString()
                val brand = binding.inputBrand.text.toString()
                val color = binding.inputColor.text.toString()
                val type = binding.inputType.text.toString()
                val model = binding.inputModel.text.toString()
                val price = binding.inputPrice.text.toString().toDoubleOrNull() ?: 0.0

                val bicicletaDTO = BicicletaDTO(code, brand, color, type, model, price)

                if(bd.validateBicicletaExists(code)){
                    Toast.makeText(this, "¡Ya existe una bicicleta con ese código!", Toast.LENGTH_SHORT).show()
                }else{
                    bd.insertBicicleta(bicicletaDTO)
                    Toast.makeText(this, "¡Bicicleta agregada!", Toast.LENGTH_SHORT).show()
                    clearForm()
                }
            }else{
                val code = binding.inputCode.text.toString()
                val brand = binding.inputBrand.text.toString()
                val color = binding.inputColor.text.toString()
                val type = binding.inputType.text.toString()
                val model = binding.inputModel.text.toString()
                val price = binding.inputPrice.text.toString().toDoubleOrNull() ?: 0.0

                val bicicletaDTO = BicicletaDTO(code, brand, color, type, model, price)
                bd.updateBicicleta(bicicletaDTO)
                Toast.makeText(this, "¡Bicicleta actualizada!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, ShowBicicletaActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun clearForm() {
        binding.inputCode.setText("")
        binding.inputBrand.setText("")
        binding.inputColor.setText("")
        binding.inputType.setText("")
        binding.inputModel.setText("")
        binding.inputPrice.setText("")
    }
}