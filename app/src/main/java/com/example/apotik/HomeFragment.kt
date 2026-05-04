package com.example.apotik

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.cardview.widget.CardView

class HomeFragment : Fragment(R.layout.activity_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Inisialisasi Search Bar
        val etSearch = view.findViewById<EditText>(R.id.etSearch)
        
        val btn1 = view.findViewById<Button>(R.id.btnBeliObat1)
        val btnV = view.findViewById<Button>(R.id.btnBeliVitamin)
        val btnH = view.findViewById<Button>(R.id.btnBeliHerbal)
        val btn2 = view.findViewById<Button>(R.id.btnBeliObat2) // Amoxicillin

        val cardObat1 = btn1?.parent?.parent as? CardView
        val cardObat2 = btn2?.parent?.parent as? CardView
        val cardVitamin = btnV?.parent?.parent as? CardView
        val cardHerbal = btnH?.parent?.parent as? CardView

        // 2. Logika Pencarian
        etSearch?.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString().lowercase()
                
                cardObat1?.visibility = if ("paracetamol".contains(query)) View.VISIBLE else View.GONE
                cardObat2?.visibility = if ("amoxicillin".contains(query)) View.VISIBLE else View.GONE
                cardVitamin?.visibility = if ("vitamin c".contains(query)) View.VISIBLE else View.GONE
                cardHerbal?.visibility = if ("tolak angin".contains(query)) View.VISIBLE else View.GONE
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // 3. Inisialisasi Klik Tambah Keranjang dengan Harga Asli
        btn1?.setOnClickListener { addToCart("Paracetamol", 12000) }
        btn2?.setOnClickListener { addToCart("Amoxicillin", 25000) }
        btnV?.setOnClickListener { addToCart("Vitamin C", 35000) }
        btnH?.setOnClickListener { addToCart("Tolak Angin", 5000) }

        // 4. Inisialisasi Kategori
        view.findViewById<LinearLayout>(R.id.menuObat)?.setOnClickListener { 
            Toast.makeText(requireContext(), "Kategori Obat", Toast.LENGTH_SHORT).show() 
        }
    }

    private fun addToCart(productName: String, productPrice: Int) {
        // Simpan sebagai object CartItem (Nama + Harga)
        CartActivity.cartItems.add(CartItem(productName, productPrice))
        Toast.makeText(requireContext(), "$productName masuk keranjang", Toast.LENGTH_SHORT).show()
    }
}
