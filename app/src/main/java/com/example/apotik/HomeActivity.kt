package com.example.apotik

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Bottom Navigation dihapus dari sini karena sudah dihapus di activity_home.xml
        // Gunakan MainActivity untuk navigasi berbasis Fragment
    }
}
