package com.example.recyclerviewkontak

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.daftarkontakdenganfoto.Kontak
import com.example.daftarkontakdenganfoto.R

class KontakAdapter(
    private val kontakList: List<Kontak>
) : RecyclerView.Adapter<KontakAdapter.KontakViewHolder>() {

    class KontakViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivFoto: ImageView = itemView.findViewById(R.id.ivFoto)
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvNomor: TextView = itemView.findViewById(R.id.tvNomor)
        val btnCall: Button = itemView.findViewById(R.id.btnCall)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KontakViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_kontak, parent, false)
        return KontakViewHolder(view)
    }

    override fun onBindViewHolder(holder: KontakViewHolder, position: Int) {
        val kontak = kontakList[position]

        holder.ivFoto.setImageResource(kontak.fotoResId)
        holder.tvNama.text = kontak.nama
        holder.tvNomor.text = kontak.nomor

        // Klik pada item
        holder.itemView.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Detail: ${kontak.nama}",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Klik pada tombol Call
        holder.btnCall.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Memanggil ${kontak.nama}...",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = kontakList.size
}