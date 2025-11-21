package com.edu.uptc.ejerciciosdidacticos.showventa.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityShowVentaBinding
import com.edu.uptc.ejerciciosdidacticos.VentaAdapter
import com.edu.uptc.ejerciciosdidacticos.venta.data.VentaDatabaseHelper

class ShowVentaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShowVentaBinding
    private lateinit var bd: VentaDatabaseHelper
    private lateinit var adapter: VentaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowVentaBinding.inflate(layoutInflater)
        bd = VentaDatabaseHelper(this)
        adapter = VentaAdapter(bd.getVentas(), this)
        setContentView(binding.root)

        binding.idRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.idRecyclerView.adapter = adapter

        binding.idButtonBack.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        adapter.refreshData(bd.getVentas())
    }
}