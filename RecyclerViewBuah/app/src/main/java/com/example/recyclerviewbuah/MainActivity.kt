package com.example.recyclerviewbuah

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        // Data buah
        val daftarBuah = listOf(
            "Apel",
            "Pisang",
            "Jeruk",
            "Mangga",
            "Anggur",
            "Semangka",
            "Melon",
            "Pepaya",
            "Jambu",
            "Nanas",
            "Durian",
            "Rambutan",
            "Manggis",
            "Salak",
            "Markisa"
        )

        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = BuahAdapter(daftarBuah)
        recyclerView.adapter = adapter
    }
}