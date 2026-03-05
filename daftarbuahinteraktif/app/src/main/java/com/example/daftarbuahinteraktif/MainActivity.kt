package com.example.daftarbuahinteraktif

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var editTextBuah: EditText
    private lateinit var buttonTambah: Button

    private val daftarBuah = mutableListOf(
        "Apel", "Pisang", "Jeruk", "Mangga", "Anggur",
        "Semangka", "Melon", "Pepaya", "Jambu", "Nanas",
        "Durian", "Rambutan", "Manggis", "Salak", "Markisa"
    )

    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listViewBuah)
        editTextBuah = findViewById(R.id.editTextBuah)
        buttonTambah = findViewById(R.id.buttonTambah)

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            daftarBuah
        )

        listView.adapter = adapter

        // Klik item
        listView.setOnItemClickListener { parent, view, position, id ->
            val buahTerpilih = parent.getItemAtPosition(position) as String
            Toast.makeText(this, "Anda memilih $buahTerpilih", Toast.LENGTH_SHORT).show()
        }

        // Tombol tambah
        buttonTambah.setOnClickListener {
            val buahBaru = editTextBuah.text.toString().trim()

            if (buahBaru.isNotEmpty()) {
                daftarBuah.add(buahBaru)
                adapter.notifyDataSetChanged()
                editTextBuah.text.clear()
            } else {
                Toast.makeText(
                    this,
                    "Masukkan nama buah terlebih dahulu",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}