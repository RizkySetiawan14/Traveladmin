package com.example.traveladmin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var carAdapter: CarAdapter
    private var carList = mutableListOf<Car>()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        fabAdd = findViewById(R.id.fabAdd)

        carAdapter = CarAdapter(carList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = carAdapter

        fabAdd.setOnClickListener {
            val intent = Intent(this, AddCarActivity::class.java)
            startActivity(intent)
        }

        loadCars()
    }

    override fun onResume() {
        super.onResume()
        loadCars()
    }

    private fun loadCars() {
        db.collection("cars").get()
            .addOnSuccessListener { result ->
                carList.clear()
                for (doc in result) {
                    val car = doc.toObject(Car::class.java)
                    car.id = doc.id
                    carList.add(car)
                }
                carAdapter.notifyDataSetChanged()
            }
    }
}
