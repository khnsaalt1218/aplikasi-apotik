package com.example.apotik

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

// Data class untuk menampung Nama dan Harga produk
data class CartItem(val name: String, val price: Int)

class CartActivity : AppCompatActivity() {

    companion object {
        // List sekarang menampung object CartItem (Nama + Harga)
        val cartItems = ArrayList<CartItem>()
    }

    private lateinit var gvCart: GridView
    private lateinit var layoutEmptyCart: LinearLayout
    private lateinit var layoutCheckout: View
    private lateinit var tvTotalPrice: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        gvCart = findViewById(R.id.gvCart)
        layoutEmptyCart = findViewById(R.id.layoutEmptyCart)
        layoutCheckout = findViewById(R.id.layoutCheckout)
        tvTotalPrice = findViewById(R.id.tvTotalPrice)
        val btnCheckout = findViewById<Button>(R.id.btnCheckout)

        updateUI()

        btnCheckout.setOnClickListener {
            Toast.makeText(this, "Checkout Berhasil! Pesanan Anda akan segera dikirim.", Toast.LENGTH_LONG).show()
            cartItems.clear()
            updateUI()
        }
    }

    private fun updateUI() {
        if (cartItems.isEmpty()) {
            layoutEmptyCart.visibility = View.VISIBLE
            gvCart.visibility = View.GONE
            layoutCheckout.visibility = View.GONE
        } else {
            layoutEmptyCart.visibility = View.GONE
            gvCart.visibility = View.VISIBLE
            layoutCheckout.visibility = View.VISIBLE

            val adapter = CartAdapter(this, cartItems)
            gvCart.adapter = adapter

            // Hitung total harga asli dari semua item di keranjang
            val total = cartItems.sumOf { it.price }
            tvTotalPrice.text = "Rp ${String.format("%,d", total).replace(',', '.')}"
        }
    }

    inner class CartAdapter(context: Context, private val items: ArrayList<CartItem>) :
        ArrayAdapter<CartItem>(context, R.layout.item_cart, items) {

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false)

            val tvName = view.findViewById<TextView>(R.id.tvProductName)
            val tvPrice = view.findViewById<TextView>(R.id.tvProductPrice) // Kita akan tambah ID ini di XML
            val btnDelete = view.findViewById<ImageButton>(R.id.btnDelete)

            val currentItem = items[position]
            tvName.text = currentItem.name
            tvPrice.text = "Rp ${String.format("%,d", currentItem.price).replace(',', '.')}"

            btnDelete.setOnClickListener {
                items.removeAt(position)
                notifyDataSetChanged()
                updateUI()
                Toast.makeText(context, "${currentItem.name} dihapus", Toast.LENGTH_SHORT).show()
            }

            return view
        }
    }
}
