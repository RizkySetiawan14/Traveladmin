package com.example.traveladmin

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class AddCarActivity : AppCompatActivity() {

    private lateinit var etNamaMobil: EditText
    private lateinit var etJadwal: EditText
    private lateinit var etHargaSewa: EditText
    private lateinit var spinnerStatus: Spinner
    private lateinit var btnSave: Button

    private val db = FirebaseFirestore.getInstance()
    private var carId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_car)

        etNamaMobil = findViewById(R.id.etNamaMobil)
        etJadwal = findViewById(R.id.etJadwal)
        etHargaSewa = findViewById(R.id.etHargaSewa)
        spinnerStatus = findViewById(R.id.spinnerStatus)
        btnSave = findViewById(R.id.btnSave)

        val statusList = listOf("Aktif", "Tidak Aktif")
        spinnerStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusList)

        // Ambil data intent (jika edit)
        carId = intent.getStringExtra("carId")
        etNamaMobil.setText(intent.getStringExtra("namaMobil"))
        etJadwal.setText(intent.getStringExtra("jadwal"))
        etHargaSewa.setText(intent.getStringExtra("hargaSewa"))

        val currentStatus = intent.getStringExtra("status")
        val pos = statusList.indexOf(currentStatus)
        if (pos >= 0) spinnerStatus.setSelection(pos)

        btnSave.setOnClickListener { saveCar() }
    }

    private fun saveCar() {
        val namaMobil = etNamaMobil.text.toString().trim()
        val jadwal = etJadwal.text.toString().trim()
        val hargaSewa = etHargaSewa.text.toString().trim()
        val status = spinnerStatus.selectedItem.toString()

        if (namaMobil.isEmpty() || jadwal.isEmpty() || hargaSewa.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
            return
        }

        val data = hashMapOf(
            "namaMobil" to namaMobil,
            "jadwal" to jadwal,
            "hargaSewa" to hargaSewa,
            "status" to status
        )

        if (carId == null) {
            db.collection("cars").add(data)
                .addOnSuccessListener {
                    Toast.makeText(this, "Mobil berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Gagal menambah mobil", Toast.LENGTH_SHORT).show()
                }
        } else {
            db.collection("cars").document(carId!!).set(data)
                .addOnSuccessListener {
                    Toast.makeText(this, "Data berhasil diperbarui", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Gagal memperbarui data", Toast.LENGTH_SHORT).show()
                }
        }
    }
}
