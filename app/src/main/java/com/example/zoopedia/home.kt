package com.example.zoopedia

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvWelcome = view.findViewById<TextView>(R.id.tvWelcomeUser)

        // Mengambil nama user yang disimpan saat login
        val sharedPref = requireActivity().getSharedPreferences("UserAcc", Context.MODE_PRIVATE)
        val userName = sharedPref.getString("currentUser", "User")

        tvWelcome.text = "Halo, $userName!"
    }
}