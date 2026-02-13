package com.example.zoopedia

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main) // Pastikan layout ini berisi desain Login (Gambar 1)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val dbHelper = DatabaseHelper(this)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)
        val etUsername = findViewById<EditText>(R.id.etUserLogin)
        val etPassword = findViewById<EditText>(R.id.etPassLogin)


        btnMasuk.setOnClickListener {
            val userIn = etUsername.text.toString()
            val passIn = etPassword.text.toString()

            val isExist = dbHelper.checkUser(userIn, passIn)
            val sharedPref = getSharedPreferences("UserAcc", MODE_PRIVATE)
            sharedPref.edit().putString("currentUser", userIn).apply()

            if (isExist) {
                startActivity(Intent(this, DashboardActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Login Gagal! Akun belum ada.", Toast.LENGTH_SHORT).show()
            }
        }
        val btnreg = findViewById<TextView>(R.id.btnReg)
        btnreg.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}