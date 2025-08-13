package com.example.transbdglive.adapter

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.transbdglive.R
import com.example.transbdglive.model.Halte

class HalteAdapter(private var halteList: List<Halte>) :
    RecyclerView.Adapter<HalteAdapter.HalteViewHolder>() {

    private var halteListFull: List<Halte> = ArrayList(halteList)

    class HalteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitikLokasi: TextView = itemView.findViewById(R.id.tvTitikLokasi)
        val tvKecamatan: TextView = itemView.findViewById(R.id.tvKecamatan)
        val tvJalan: TextView = itemView.findViewById(R.id.tvJalan)
        val tvKeterangan: TextView = itemView.findViewById(R.id.tvKeterangan)
        val tvTahun: TextView = itemView.findViewById(R.id.tvTahun)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HalteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_halte, parent, false)
        return HalteViewHolder(view)
    }

    override fun onBindViewHolder(holder: HalteViewHolder, position: Int) {
        val halte = halteList[position]

        holder.tvTitikLokasi.text = halte.titik_lokasi
        holder.tvKecamatan.text = "${halte.bps_nama_kecamatan} (${halte.bps_nama_kabupaten_kota})"
        holder.tvJalan.text = halte.ruas_jalan
        holder.tvKeterangan.text = "Keterangan: ${halte.keterangan}"
        holder.tvTahun.text = "Tahun: ${halte.tahun}"

        // Klik item → buka Google Maps
        holder.itemView.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0,0?q=${Uri.encode(halte.titik_lokasi + " " + halte.ruas_jalan)}")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps") // Pastikan buka di Google Maps
            it.context.startActivity(mapIntent)
        }
    }

    override fun getItemCount(): Int = halteList.size

    @SuppressLint("NotifyDataSetChanged")
    fun filter(query: String) {
        halteList = if (query.isEmpty()) {
            halteListFull
        } else {
            halteListFull.filter {
                it.titik_lokasi.contains(query, ignoreCase = true) ||
                        it.bps_nama_kecamatan.contains(query, ignoreCase = true)
            }
        }
        notifyDataSetChanged()
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateData(newList: List<Halte>) {
        halteList = newList
        halteListFull = ArrayList(newList)
        notifyDataSetChanged()
    }
}
