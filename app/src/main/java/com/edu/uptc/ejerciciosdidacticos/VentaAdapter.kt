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
import com.edu.uptc.ejerciciosdidacticos.venta.data.VentaDTO
import com.edu.uptc.ejerciciosdidacticos.venta.data.VentaDatabaseHelper
import com.edu.uptc.ejerciciosdidacticos.venta.ui.FormVentaActivity
import com.google.android.material.button.MaterialButton

class VentaAdapter(private var ventas: List<VentaDTO>, private var context: Context): RecyclerView.Adapter<VentaAdapter.VentaViewHolder>() {

    private val db: VentaDatabaseHelper = VentaDatabaseHelper(context)

    class VentaViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val bikeCode = itemView.findViewById<TextView>(R.id.idBikeCode)
        val customerName = itemView.findViewById<TextView>(R.id.idCustomerName)
        val quantity = itemView.findViewById<TextView>(R.id.idQuantity)
        val totalAmount = itemView.findViewById<TextView>(R.id.idTotalAmount)
        val saleDate = itemView.findViewById<TextView>(R.id.idSaleDate)
        val updateButton = itemView.findViewById<MaterialButton>(R.id.buttonUpdate)
        val deleteButton = itemView.findViewById<MaterialButton>(R.id.buttonDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VentaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.card_venta, parent, false)
        return VentaViewHolder(view)
    }

    override fun onBindViewHolder(holder: VentaViewHolder, position: Int) {
        val venta = this.ventas[position]
        holder.bikeCode.text = "Código Bici: ${venta.bikeCode}"
        holder.customerName.text = "Cliente: ${venta.customerName}"
        holder.quantity.text = "Cantidad: ${venta.quantity}"
        holder.totalAmount.text = "Total: $${venta.totalAmount}"
        holder.saleDate.text = "Fecha: ${venta.saleDate}"

        holder.deleteButton.setOnClickListener {
            val builder = AlertDialog.Builder(this.context)
            builder.setTitle("Confirmar acción")
            builder.setMessage("¿Estás seguro de que quieres eliminar esta venta?")

            builder.setPositiveButton("Sí") { dialog, _ ->
                db.deleteVentaById(venta.id)
                this.refreshData(db.getVentas())
                Toast.makeText(holder.itemView.context, "¡Venta eliminada!", Toast.LENGTH_SHORT).show()
            }

            builder.setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
            builder.show()
        }

        holder.updateButton.setOnClickListener {
            val intent = Intent(holder.itemView.context, FormVentaActivity::class.java).apply {
                putExtra("action_type", "UPDATE")
                putExtra("venta_id", venta.id)
            }
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return ventas.size
    }

    fun refreshData(newVentas: List<VentaDTO>){
        this.ventas = newVentas
        notifyDataSetChanged()
    }
}