package com.edu.uptc.ejerciciosdidacticos

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.edu.uptc.ejerciciosdidacticos.bicicleta.data.BicicletaDTO
import com.edu.uptc.ejerciciosdidacticos.bicicleta.data.BicicletaDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.bicicleta.ui.FormBicicletaActivity
import com.google.android.material.button.MaterialButton

class BicicletaAdapter(private var bicicletas: List<BicicletaDTO>, private var context: Context): RecyclerView.Adapter<BicicletaAdapter.BicicletaViewHolder>() {

    private val db: BicicletaDatabaseHelper = BicicletaDatabaseHelper(context)

    class BicicletaViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val code = itemView.findViewById<TextView>(R.id.idCode)
        val brand = itemView.findViewById<TextView>(R.id.idBrand)
        val color = itemView.findViewById<TextView>(R.id.idColor)
        val type = itemView.findViewById<TextView>(R.id.idType)
        val model = itemView.findViewById<TextView>(R.id.idModel)
        val price = itemView.findViewById<TextView>(R.id.idPrice)
        val updateButton = itemView.findViewById<MaterialButton>(R.id.buttonUpdate)
        val deleteButton = itemView.findViewById<MaterialButton>(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BicicletaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.card_bicicleta, parent, false)
        return BicicletaViewHolder(view)
    }

    override fun onBindViewHolder(holder: BicicletaViewHolder, position: Int) {
        val bicicleta = this.bicicletas[position]
        holder.code.text = "Código: ${bicicleta.code}"
        holder.brand.text = "Marca: ${bicicleta.brand}"
        holder.color.text = "Color: ${bicicleta.color}"
        holder.type.text = "Tipo: ${bicicleta.type}"
        holder.model.text = "Modelo: ${bicicleta.model}"
        holder.price.text = "Precio: $${bicicleta.price}"

        holder.deleteButton.setOnClickListener {
            val builder = AlertDialog.Builder(this.context)
            builder.setTitle("Confirmar acción")
            builder.setMessage("¿Estás seguro de que quieres eliminar esta bicicleta?")

            builder.setPositiveButton("Sí") { dialog, _ ->
                db.deleteBicicletaByCode(bicicleta.code)
                this.refreshData(db.getBicicletas())
                Toast.makeText(holder.itemView.context, "¡Bicicleta eliminada!", Toast.LENGTH_SHORT).show()
            }

            builder.setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
            builder.show()
        }

        holder.updateButton.setOnClickListener {
            val intent = Intent(holder.itemView.context, FormBicicletaActivity::class.java).apply {
                putExtra("action_type", "UPDATE")
                putExtra("bike_code", bicicleta.code)
            }
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return bicicletas.size
    }

    fun refreshData(newBicicletas: List<BicicletaDTO>){
        this.bicicletas = newBicicletas
        notifyDataSetChanged()
    }
}