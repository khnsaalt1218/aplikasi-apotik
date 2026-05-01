package com.example.apotik

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AccountActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_account)

        // Cari tombol Logout secara manual (Kotlin Synthetics sudah deprecated)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Logika tombol Logout
        btnLogout.setOnClickListener {
            // Kembali ke halaman Login & Hapus history stack
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
