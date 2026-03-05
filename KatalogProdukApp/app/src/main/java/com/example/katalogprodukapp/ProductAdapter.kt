package com.example.katalogprodukapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import android.widget.BaseAdapter

class ProductAdapter(
    private val originalList: MutableList<Product>,
    private val filteredList: MutableList<Product>
) : BaseAdapter() {

    override fun getCount(): Int = filteredList.size

    override fun getItem(position: Int): Any = filteredList[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val view = convertView ?: LayoutInflater.from(parent?.context)
            .inflate(R.layout.item_product, parent, false)

        val icon = view.findViewById<ImageView>(R.id.ivIcon)
        val name = view.findViewById<TextView>(R.id.tvNama)
        val price = view.findViewById<TextView>(R.id.tvHarga)
        val rating = view.findViewById<TextView>(R.id.tvRating)
        val category = view.findViewById<TextView>(R.id.tvCategory)
        val btnKeranjang = view.findViewById<Button>(R.id.btnKeranjang)

        val product = filteredList[position]

        icon.setImageResource(product.iconResId)
        name.text = product.name
        price.text = "Rp ${product.price}"
        rating.text = "Rating: ${product.rating}"
        category.text = "Kategori: ${product.category}"

        btnKeranjang.setOnClickListener {
            Toast.makeText(
                parent?.context,
                "${product.name} ditambahkan ke keranjang",
                Toast.LENGTH_SHORT
            ).show()
        }

        return view
    }

    // FILTER SEARCH
    fun filterByName(query: String?) {
        filteredList.clear()

        if (query.isNullOrEmpty()) {
            filteredList.addAll(originalList)
        } else {
            val q = query.lowercase()
            for (product in originalList) {
                if (product.name.lowercase().contains(q)) {
                    filteredList.add(product)
                }
            }
        }

        notifyDataSetChanged()
    }

    // SORT HARGA
    fun sortByPrice() {
        filteredList.sortBy { it.price }
        notifyDataSetChanged()
    }

    // SORT RATING
    fun sortByRating() {
        filteredList.sortByDescending { it.rating }
        notifyDataSetChanged()
    }
}