package kz.ramazan.technest.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import kz.ramazan.technest.MainActivity
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ShopStore
import java.text.NumberFormat
import java.util.Locale

class CartFragment : Fragment(R.layout.fragment_cart) {

    private lateinit var adapter: CartAdapter
    private lateinit var total: TextView
    private lateinit var empty: TextView
    private lateinit var checkout: MaterialButton

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        total = view.findViewById(R.id.textTotal)
        empty = view.findViewById(R.id.textCartEmpty)
        checkout = view.findViewById(R.id.buttonCheckout)

        adapter = CartAdapter(ShopStore.cartProducts()) { refresh() }

        view.findViewById<RecyclerView>(R.id.recyclerCart).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@CartFragment.adapter
        }

        checkout.setOnClickListener {
            val order = ShopStore.checkout()
            if (order == null) {
                Toast.makeText(requireContext(), "Корзина пустая", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    requireContext(),
                    "Заказ №${order.id} оформлен",
                    Toast.LENGTH_LONG
                ).show()
                refresh()
            }
        }

        refresh()
    }

    override fun onResume() {
        super.onResume()
        if (::adapter.isInitialized) refresh()
    }

    private fun refresh() {
        val data = ShopStore.cartProducts()
        adapter.submit(data)

        empty.isVisible = data.isEmpty()
        checkout.isEnabled = data.isNotEmpty()

        total.text = "Итого: " +
            NumberFormat.getNumberInstance(Locale("ru", "KZ")).format(ShopStore.cartTotal()) +
            " ₸"

        (activity as? MainActivity)?.refreshBadges()
    }
}
