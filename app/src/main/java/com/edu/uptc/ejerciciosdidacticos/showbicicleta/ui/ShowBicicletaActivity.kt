package com.edu.uptc.ejerciciosdidacticos.showbicicleta.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.edu.uptc.ejerciciosdidacticos.HomeActivity
import com.edu.uptc.ejerciciosdidacticos.bicicleta.data.BicicletaDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.databinding.ActivityShowBicicletaBinding
import com.edu.uptc.ejerciciosdidacticos.BicicletaAdapter

class ShowBicicletaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShowBicicletaBinding
    private lateinit var bd: BicicletaDatabaseHelper
    private lateinit var adapter: BicicletaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowBicicletaBinding.inflate(layoutInflater)
        bd = BicicletaDatabaseHelper(this)
        adapter = BicicletaAdapter(bd.getBicicletas(), this)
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
        adapter.refreshData(bd.getBicicletas())
    }
}