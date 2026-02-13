package com.example.zoopedia

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HewanAdapter(private var listHewan: List<Hewan>) : RecyclerView.Adapter<HewanAdapter.HewanViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HewanViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_hewan, parent, false)
        return HewanViewHolder(view)
    }

    override fun onBindViewHolder(holder: HewanViewHolder, position: Int) {
        val hewan = listHewan[position]
        holder.nama.text = hewan.nama

        // PERBAIKAN: Ubah .deskripsi menjadi .deskripsiSingkat agar tidak merah
        holder.deskripsi.text = hewan.deskripsiSingkat

        holder.gambar.setImageResource(hewan.gambar)

        // LOGIKA KLIK: Pindah ke DetailHewanActivity
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailHewanActivity::class.java)

            // Mengirim semua data ke halaman detail
            intent.putExtra("NAMA_HEWAN", hewan.nama)
            intent.putExtra("DESC_LENGKAP", hewan.deskripsiLengkap)
            intent.putExtra("GAMBAR_HEWAN", hewan.gambar)
            intent.putExtra("LOKASI_HABITAT", hewan.lokasiHabitat)
            intent.putExtra("MAKANAN_HEWAN", hewan.makanan)
            intent.putExtra("FAKTA1", hewan.fakta1)
            intent.putExtra("FAKTA2", hewan.fakta2)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listHewan.size

    class HewanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nama: TextView = itemView.findViewById(R.id.txtNamaHewan)
        val deskripsi: TextView = itemView.findViewById(R.id.txtDeskripsiHewan)
        val gambar: ImageView = itemView.findViewById(R.id.imgHewan)
    }

    fun updateList(newList: List<Hewan>) {
        this.listHewan = newList
        notifyDataSetChanged()
    }
}