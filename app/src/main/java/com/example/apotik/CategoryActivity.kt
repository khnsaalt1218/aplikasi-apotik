package com.example.apotik

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CategoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        // Cari View secara manual karena Kotlin Synthetics sudah deprecated
        val tvCategoryTitle = findViewById<TextView>(R.id.tvCategoryTitle)

        // Ambil nama kategori yang dikirim dari Home
        val categoryName = intent.getStringExtra("CATEGORY_NAME")
        tvCategoryTitle.text = categoryName ?: "Kategori"
    }
}
