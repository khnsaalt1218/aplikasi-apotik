package com.example.apotik

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class NotificationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)

        // Karena ini halaman dummy, kita tidak perlu logika khusus
        // Tombol 'Back' di HP otomatis akan berfungsi kembali ke Home
    }
}