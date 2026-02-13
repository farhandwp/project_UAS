package com.example.zoopedia

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class KategoriFragment : Fragment(R.layout.fragment_kategori) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cardDarat = view.findViewById<CardView>(R.id.cardDarat)
        val cardAir = view.findViewById<CardView>(R.id.cardAir)
        val cardUdara = view.findViewById<CardView>(R.id.cardUdara)

        cardDarat.setOnClickListener {
            val intent = Intent(requireContext(), DaftarHewanActivity::class.java)
            intent.putExtra("EXTRA_HABITAT", "Darat")
            startActivity(intent)
        }

        cardAir.setOnClickListener {
            val intent = Intent(requireContext(), DaftarHewanActivity::class.java)
            intent.putExtra("EXTRA_HABITAT", "Air") // Kirim kategori Air
            startActivity(intent)
        }

        cardUdara.setOnClickListener {
            val intent = Intent(requireContext(), DaftarHewanActivity::class.java)
            intent.putExtra("EXTRA_HABITAT", "Udara") // Kirim kategori Udara
            startActivity(intent)
        }
    }
}