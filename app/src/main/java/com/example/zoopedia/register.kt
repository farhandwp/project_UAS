package com.example.zoopedia

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        val btnDaftar = findViewById<Button>(R.id.btnDaftar)
        val tvLogin = findViewById<TextView>(R.id.tvKembaliLogin)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val dbHelper = DatabaseHelper(this)

        btnDaftar.setOnClickListener {
            val user = etUsername.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            if (user.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty()) {
                // --- PROSES SIMPAN DATA KE SHAREDPREFERENCES ---
                val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.putString("USERNAME", user)
                editor.putString("EMAIL", email)
                editor.apply() // Menyimpan data di background

                // Simpan ke SQLite untuk Login
                val result = dbHelper.registerUser(user, pass)
                if (result != -1L) {
                    Toast.makeText(this, "Berhasil Daftar, $user!", Toast.LENGTH_SHORT).show()
                    finish() // Kembali ke Login
                } else {
                    Toast.makeText(this, "Gagal Daftar atau Username sudah ada!", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show()
            }
        }

        tvLogin.setOnClickListener { finish() }
    }
}