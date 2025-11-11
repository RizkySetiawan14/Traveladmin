package com.example.traveladmin

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class CarAdapter(private val carList: MutableList<Car>) :
    RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_car, parent, false)
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        val car = carList[position]
        holder.tvNamaMobil.text = car.namaMobil
        holder.tvJadwal.text = "Jadwal: ${car.jadwal}"
        holder.tvHargaSewa.text = "Harga Sewa: ${car.hargaSewa}"
        holder.tvStatus.text = "Status: ${car.status}"

        holder.btnEdit.setOnClickListener {
            val intent = Intent(holder.itemView.context, AddCarActivity::class.java)
            intent.putExtra("carId", car.id)
            intent.putExtra("namaMobil", car.namaMobil)
            intent.putExtra("jadwal", car.jadwal)
            intent.putExtra("hargaSewa", car.hargaSewa)
            intent.putExtra("status", car.status)
            holder.itemView.context.startActivity(intent)
        }

        holder.btnDelete.setOnClickListener {
            car.id?.let { id ->
                db.collection("cars").document(id).delete()
            }
        }
    }

    override fun getItemCount(): Int = carList.size

    class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNamaMobil: TextView = itemView.findViewById(R.id.tvNamaMobil)
        val tvJadwal: TextView = itemView.findViewById(R.id.tvJadwal)
        val tvHargaSewa: TextView = itemView.findViewById(R.id.tvHarga)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }
}
