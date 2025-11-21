package com.edu.uptc.ejerciciosdidacticos.venta.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.bicicleta.data.BicicletaDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityFormVentaBinding
import com.edu.uptc.ejerciciosdidacticos.showventa.ui.ShowVentaActivity
import com.edu.uptc.ejerciciosdidacticos.venta.data.VentaDTO
import com.edu.uptc.ejerciciosdidacticos.venta.data.VentaDatabaseHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FormVentaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormVentaBinding
    private lateinit var bdVenta: VentaDatabaseHelper
    private lateinit var bdBicicleta: BicicletaDatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormVentaBinding.inflate(layoutInflater)
        bdVenta = VentaDatabaseHelper(this)
        bdBicicleta = BicicletaDatabaseHelper(this)
        setContentView(binding.root)

        val operationType = intent.getStringExtra("action_type")
        if(operationType.equals("UPDATE")){
            val ventaId = intent.getIntExtra("venta_id", -1)
            if(ventaId == -1){
                finish()
            }

            val venta = bdVenta.getVentaById(ventaId)
            binding.inputBikeCode.setText(venta.bikeCode)
            binding.inputCustomerName.setText(venta.customerName)
            binding.inputQuantity.setText(venta.quantity.toString())
            binding.inputTotalAmount.setText(venta.totalAmount.toString())
            binding.inputSaleDate.setText(venta.saleDate)
            
            // En modo actualización, el código de bicicleta no se puede editar
            binding.inputBikeCode.isEnabled = false
        } else {
            // En modo creación, establecer fecha actual
            val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
            binding.inputSaleDate.setText(currentDate)
        }

        binding.buttonBack.setOnClickListener {
            if(operationType.equals("CREATE")){
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
            }else{
                val intent = Intent(this, ShowVentaActivity::class.java)
                startActivity(intent)
            }
        }

        binding.buttonAccept.setOnClickListener {
            if(operationType.equals("CREATE")){
                val bikeCode = binding.inputBikeCode.text.toString()
                val customerName = binding.inputCustomerName.text.toString()
                val quantity = binding.inputQuantity.text.toString().toIntOrNull() ?: 0
                val totalAmount = binding.inputTotalAmount.text.toString().toDoubleOrNull() ?: 0.0
                val saleDate = binding.inputSaleDate.text.toString()

                // Validar que la bicicleta exista
                if(!bdBicicleta.validateBicicletaExists(bikeCode)){
                    Toast.makeText(this, "¡No existe una bicicleta con ese código!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // Validar que la bicicleta no tenga ya una venta
                if(bdVenta.getVentaByBikeCode(bikeCode) != null){
                    Toast.makeText(this, "¡Esta bicicleta ya tiene una venta registrada!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val ventaDTO = VentaDTO(0, bikeCode, customerName, quantity, totalAmount, saleDate)
                val result = bdVenta.insertVenta(ventaDTO)
                if(result != -1L){
                    Toast.makeText(this, "¡Venta registrada!", Toast.LENGTH_SHORT).show()
                    clearForm()
                } else {
                    Toast.makeText(this, "¡Error al registrar la venta!", Toast.LENGTH_SHORT).show()
                }
            }else{
                val ventaId = intent.getIntExtra("venta_id", -1)
                val bikeCode = binding.inputBikeCode.text.toString()
                val customerName = binding.inputCustomerName.text.toString()
                val quantity = binding.inputQuantity.text.toString().toIntOrNull() ?: 0
                val totalAmount = binding.inputTotalAmount.text.toString().toDoubleOrNull() ?: 0.0
                val saleDate = binding.inputSaleDate.text.toString()

                val ventaDTO = VentaDTO(ventaId, bikeCode, customerName, quantity, totalAmount, saleDate)
                bdVenta.updateVenta(ventaDTO)
                Toast.makeText(this, "¡Venta actualizada!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, ShowVentaActivity::class.java)
                startActivity(intent)
            }
        }
    }

    private fun clearForm() {
        binding.inputBikeCode.setText("")
        binding.inputCustomerName.setText("")
        binding.inputQuantity.setText("")
        binding.inputTotalAmount.setText("")
        val currentDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        binding.inputSaleDate.setText(currentDate)
    }
}