package com.example.daftarkontakdenganfoto

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarkontakdenganfoto.R
import com.example.recyclerviewkontak.KontakAdapter

class MainActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        // Data kontak
        val kontakList = listOf(
            Kontak("Budi Santoso", "081234567890", android.R.drawable.ic_menu_call),
            Kontak("Siti Aminah", "082345678901", android.R.drawable.ic_menu_call),
            Kontak("Ahmad Fauzi", "083456789012", android.R.drawable.ic_menu_call),
            Kontak("Dewi Lestari", "084567890123", android.R.drawable.ic_menu_call),
            Kontak("Rizky Pratama", "085678901234", android.R.drawable.ic_menu_call)
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = KontakAdapter(kontakList)
    }
}