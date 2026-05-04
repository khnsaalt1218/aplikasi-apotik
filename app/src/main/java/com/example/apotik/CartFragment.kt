package com.example.apotik

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class CartFragment : Fragment(R.layout.activity_cart) {

    private lateinit var gvCart: GridView
    private lateinit var layoutEmptyCart: LinearLayout
    private lateinit var layoutCheckout: View
    private lateinit var tvTotalPrice: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        gvCart = view.findViewById(R.id.gvCart)
        layoutEmptyCart = view.findViewById(R.id.layoutEmptyCart)
        layoutCheckout = view.findViewById(R.id.layoutCheckout)
        tvTotalPrice = view.findViewById(R.id.tvTotalPrice)
        val btnCheckout = view.findViewById<Button>(R.id.btnCheckout)

        updateUI()

        btnCheckout?.setOnClickListener {
            Toast.makeText(requireContext(), "Checkout Berhasil! Pesanan Anda sedang diproses.", Toast.LENGTH_LONG).show()
            CartActivity.cartItems.clear()
            updateUI()
        }
    }

    private fun updateUI() {
        if (CartActivity.cartItems.isEmpty()) {
            layoutEmptyCart.visibility = View.VISIBLE
            gvCart.visibility = View.GONE
            layoutCheckout.visibility = View.GONE
        } else {
            layoutEmptyCart.visibility = View.GONE
            gvCart.visibility = View.VISIBLE
            layoutCheckout.visibility = View.VISIBLE

            // Gunakan Adapter yang mendukung data Nama + Harga
            val adapter = CartGridAdapter(requireContext(), CartActivity.cartItems)
            gvCart.adapter = adapter
            
            // Hitung total harga asli dari data produk
            val total = CartActivity.cartItems.sumOf { it.price }
            tvTotalPrice.text = "Rp ${String.format("%,d", total).replace(',', '.')}"
        }
    }

    inner class CartGridAdapter(context: Context, private val items: ArrayList<CartItem>) : 
        ArrayAdapter<CartItem>(context, R.layout.item_cart, items) {

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false)
            
            val tvName = view.findViewById<TextView>(R.id.tvProductName)
            val tvPrice = view.findViewById<TextView>(R.id.tvProductPrice)
            val btnDelete = view.findViewById<ImageButton>(R.id.btnDelete)
            
            val currentItem = items[position]
            tvName.text = currentItem.name
            tvPrice.text = "Rp ${String.format("%,d", currentItem.price).replace(',', '.')}"
            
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
