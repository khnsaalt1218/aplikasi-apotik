package com.example.apotik

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_main)

            val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

            // Set default fragment saat aplikasi dibuka (Home)
            if (savedInstanceState == null) {
                loadFragment(HomeFragment())
            }

            bottomNav?.setOnItemSelectedListener { item ->
                val fragment: Fragment = when (item.itemId) {
                    R.id.nav_home -> HomeFragment()
                    R.id.nav_notif -> NotificationFragment() // Diubah dari Pesan ke Notifikasi
                    R.id.nav_cart -> CartFragment()
                    R.id.nav_account -> AccountFragment()
                    else -> HomeFragment()
                }
                loadFragment(fragment)
                true
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            e.printStackTrace()
        }
    }

    private fun loadFragment(fragment: Fragment) {
        try {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit()
        } catch (e: Exception) {
            Toast.makeText(this, "Gagal memuat halaman", Toast.LENGTH_SHORT).show()
        }
    }
}
