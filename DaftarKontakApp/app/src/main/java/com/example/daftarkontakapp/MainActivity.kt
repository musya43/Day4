package com.example.daftarkontakapp

import android.os.Bundle
import android.widget.ListView
import android.widget.SearchView
import android.widget.SimpleAdapter
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: SimpleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewKontak)
        val searchView = findViewById<SearchView>(R.id.searchView)

        // Data asli (tidak berubah)
        val kontakAsli = arrayListOf<Map<String, Any>>(
            mapOf("nama" to "Budi Santoso", "nomor" to "081234567890", "foto" to R.drawable.budi),
            mapOf("nama" to "Siti Aminah", "nomor" to "082345678901", "foto" to R.drawable.siti),
            mapOf("nama" to "Ahmad Fauzi", "nomor" to "083456789012", "foto" to R.drawable.ahmad),
            mapOf("nama" to "Dewi Lestari", "nomor" to "084567890123", "foto" to R.drawable.dewi),
            mapOf("nama" to "Rizky Pratama", "nomor" to "085678901234", "foto" to R.drawable.rizky)
        )

        // Data yang ditampilkan (akan berubah saat search)
        val kontakTampil = ArrayList<Map<String, Any>>()
        kontakTampil.addAll(kontakAsli)

        val from = arrayOf("foto", "nama", "nomor")
        val to = intArrayOf(R.id.ivFoto, R.id.tvNama, R.id.tvNomor)

        adapter = SimpleAdapter(this, kontakTampil, R.layout.item_kontak, from, to)
        listView.adapter = adapter

        // Klik item -> dialog
        listView.setOnItemClickListener { _, _, position, _ ->
            val kontak = kontakTampil[position]
            val nama = kontak["nama"] as String
            val nomor = kontak["nomor"] as String

            AlertDialog.Builder(this)
                .setTitle("Detail Kontak")
                .setMessage("Nama: $nama\nNomor: $nomor")
                .setPositiveButton("OK", null)
                .show()
        }

        // Search filter (nama/nomor)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                val keyword = (newText ?: "").trim().lowercase(Locale.getDefault())

                kontakTampil.clear()

                if (keyword.isEmpty()) {
                    kontakTampil.addAll(kontakAsli)
                } else {
                    val hasil = kontakAsli.filter { kontak ->
                        val nama = (kontak["nama"] as String).lowercase(Locale.getDefault())
                        val nomor = (kontak["nomor"] as String).lowercase(Locale.getDefault())
                        nama.contains(keyword) || nomor.contains(keyword)
                    }
                    kontakTampil.addAll(hasil)
                }

                adapter.notifyDataSetChanged()
                return true
            }
        })
    }
}