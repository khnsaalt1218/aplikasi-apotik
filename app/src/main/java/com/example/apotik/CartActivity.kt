package com.example.apotik

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    companion object {
        val cartItems = ArrayList<String>()
    }

    private lateinit var gvCart: GridView
    private lateinit var layoutEmptyCart: LinearLayout
    private lateinit var layoutCheckout: View
    private lateinit var tvTotalPrice: TextView
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // Inisialisasi View (Ganti lvCart ke gvCart)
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

            adapter = CartAdapter(this, cartItems)
            gvCart.adapter = adapter

            val total = cartItems.size * 25000
            tvTotalPrice.text = "Rp $total"
        }
    }

    inner class CartAdapter(context: Context, private val items: ArrayList<String>) :
        ArrayAdapter<String>(context, R.layout.item_cart, items) {

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false)

            val tvName = view.findViewById<TextView>(R.id.tvProductName)
            val btnDelete = view.findViewById<ImageButton>(R.id.btnDelete)

            tvName.text = items[position]

            btnDelete.setOnClickListener {
                items.removeAt(position)
                notifyDataSetChanged()
                updateUI()
                Toast.makeText(context, "Produk dihapus", Toast.LENGTH_SHORT).show()
            }

            return view
        }
    }
}
