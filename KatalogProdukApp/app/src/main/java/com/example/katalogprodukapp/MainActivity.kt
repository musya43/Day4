package com.example.katalogprodukapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ProductAdapter
    private lateinit var tvFooter: TextView
    private lateinit var spinnerSort: Spinner

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val searchView = findViewById<SearchView>(R.id.searchView)
        val listView = findViewById<ListView>(R.id.lvProduk)
        spinnerSort = findViewById(R.id.spinnerSort)

        // Header & Footer
        val headerView = layoutInflater.inflate(R.layout.header_katalog, listView, false)
        val footerView = layoutInflater.inflate(R.layout.footer_katalog, listView, false)
        tvFooter = footerView.findViewById(R.id.tvFooter)

        listView.addHeaderView(headerView)
        listView.addFooterView(footerView)

        // Data produk
        val original = mutableListOf(
            Product(android.R.drawable.ic_menu_gallery, "Laptop Pro 14", 14500000, 4.6, "Elektronik"),
            Product(android.R.drawable.ic_menu_camera, "Kamera DSLR X", 7200000, 4.4, "Elektronik"),
            Product(android.R.drawable.ic_menu_call, "Headset Bluetooth", 350000, 4.2, "Aksesoris"),
            Product(android.R.drawable.ic_menu_compass, "Smartwatch Active", 1250000, 4.3, "Aksesoris"),
            Product(android.R.drawable.ic_menu_manage, "Keyboard Mechanical", 650000, 4.5, "Aksesoris"),
            Product(android.R.drawable.ic_menu_slideshow, "Monitor 24 Inch", 1850000, 4.1, "Elektronik"),
            Product(android.R.drawable.ic_menu_send, "Mouse Gaming", 275000, 4.0, "Aksesoris"),
            Product(android.R.drawable.ic_menu_edit, "SSD 1TB", 1150000, 4.7, "Komputer"),
            Product(android.R.drawable.ic_menu_agenda, "Printer Inkjet", 2150000, 4.2, "Komputer"),
            Product(android.R.drawable.ic_menu_myplaces, "Speaker Portable", 480000, 4.3, "Audio")
        )

        val filtered = mutableListOf<Product>()
        filtered.addAll(original)

        adapter = ProductAdapter(original, filtered)
        listView.adapter = adapter

        updateFooter(filtered.size)

        // Klik item
        listView.setOnItemClickListener { _, _, position, _ ->
            val index = position - listView.headerViewsCount
            if (index in filtered.indices) {
                val p = filtered[index]
                Toast.makeText(this, "Pilih: ${p.name}", Toast.LENGTH_SHORT).show()
            }
        }

        // SEARCH
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filterByName(newText)
                updateFooter(filtered.size)
                return true
            }
        })

        // DATA SORTING
        val sortOptions = arrayOf(
            "Default",
            "Harga Termurah",
            "Harga Termahal",
            "Rating Tertinggi"
        )

        val sortAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            sortOptions
        )

        spinnerSort.adapter = sortAdapter

        spinnerSort.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {

            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {

                when (position) {

                    0 -> {
                        filtered.clear()
                        filtered.addAll(original)
                    }

                    1 -> {
                        filtered.sortBy { it.price }
                    }

                    2 -> {
                        filtered.sortByDescending { it.price }
                    }

                    3 -> {
                        filtered.sortByDescending { it.rating }
                    }
                }

                adapter.notifyDataSetChanged()
                updateFooter(filtered.size)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun updateFooter(total: Int) {
        tvFooter.text = "Total produk: $total"
    }
}