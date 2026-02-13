package com.example.zoopedia

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment(R.layout.fragment_profile) {

    private lateinit var ivFotoProfil: ImageView
    private lateinit var tvNamaUser: TextView
    private lateinit var tvEmailUser: TextView

    // Launcher untuk pilih foto + Izin Akses Permanen (Anti Force Close)
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            try {
                // Mengambil izin permanen agar tidak kena SecurityException
                val contentResolver = requireContext().contentResolver
                val takeFlags: Int = Intent.FLAG_GRANT_READ_URI_PERMISSION
                contentResolver.takePersistableUriPermission(it, takeFlags)

                ivFotoProfil.setImageURI(it)

                // Simpan URI Foto ke SharedPreferences
                val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                sharedPref.edit().putString("FOTO_URI", it.toString()).apply()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Hubungkan variabel dengan ID di XML
        ivFotoProfil = view.findViewById(R.id.ivFotoProfil)
        tvNamaUser = view.findViewById(R.id.tvNamaUser)
        tvEmailUser = view.findViewById(R.id.tvEmailUser)

        // 2. Ambil data SharedPreferences
        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        // Ambil data (Gunakan default jika data belum ada)
        val name = sharedPref.getString("USERNAME", "Riyan Prayoga")
        val email = sharedPref.getString("EMAIL", "20230810023@uniku.ac.id")
        val savedFotoUri = sharedPref.getString("FOTO_URI", null)

        // 3. Tampilkan data ke layar
        tvNamaUser.text = name
        tvEmailUser.text = email

        if (savedFotoUri != null) {
            try {
                ivFotoProfil.setImageURI(Uri.parse(savedFotoUri))
            } catch (e: Exception) {
                // Jika error (misal file dihapus), kembalikan ke logo default
                ivFotoProfil.setImageResource(R.drawable.logo)
            }
        }

        // 4. Klik foto untuk ganti gambar
        ivFotoProfil.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }
    }
}