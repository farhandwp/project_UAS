package com.example.zoopedia

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailHewanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_hewan)

        // 1. Inisialisasi View dari XML
        val tvNama = findViewById<TextView>(R.id.tvNamaDetail)
        val ivGambar = findViewById<ImageView>(R.id.ivGambarDetail)
        val tvLokasi = findViewById<TextView>(R.id.tvLokasiHabitat)
        val tvMakanan = findViewById<TextView>(R.id.tvMakanan)
        val tvFakta1 = findViewById<TextView>(R.id.tvFakta1)
        val tvFakta2 = findViewById<TextView>(R.id.tvFakta2)
        val tvDesc = findViewById<TextView>(R.id.tvDeskripsiLengkap)

        // 2. Tangkap data dari Intent
        val nama = intent.getStringExtra("NAMA_HEWAN")
        val desc = intent.getStringExtra("DESC_LENGKAP")
        val imgId = intent.getIntExtra("GAMBAR_HEWAN", 0) // Gunakan nama variabel unik
        val lokasi = intent.getStringExtra("LOKASI_HABITAT")
        val makanan = intent.getStringExtra("MAKANAN_HEWAN")
        val fakta1 = intent.getStringExtra("FAKTA1")
        val fakta2 = intent.getStringExtra("FAKTA2")

        // 3. Tampilkan data ke komponen UI
        tvNama.text = nama
        tvLokasi.text = lokasi
        tvMakanan.text = makanan
        tvFakta1.text = "• $fakta1" // Tambahkan bullet point manual
        tvFakta2.text = "• $fakta2"
        tvDesc.text = desc

        if (imgId != 0) {
            ivGambar.setImageResource(imgId)
        }

    }
}