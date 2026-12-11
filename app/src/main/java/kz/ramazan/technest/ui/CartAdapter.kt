package kz.ramazan.technest.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ShopStore
import kz.ramazan.technest.model.Product
import java.text.NumberFormat
import java.util.Locale

class CartAdapter(
    private var items: List<Pair<Product, Int>>,
    private val onChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.VH>() {

    fun submit(newItems: List<Pair<Product, Int>>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(
            LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        )
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val (product, count) = items[position]
        holder.name.text = product.name
        holder.price.text =
            NumberFormat.getNumberInstance(Locale("ru", "KZ")).format(product.price) + " ₸"
        holder.count.text = count.toString()

        holder.plus.setOnClickListener {
            ShopStore.addToCart(product)
            onChanged()
        }

        holder.minus.setOnClickListener {
            ShopStore.removeFromCart(product)
            onChanged()
        }
    }

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.cartName)
        val price: TextView = view.findViewById(R.id.cartPrice)
        val count: TextView = view.findViewById(R.id.cartCount)
        val plus: MaterialButton = view.findViewById(R.id.buttonPlus)
        val minus: MaterialButton = view.findViewById(R.id.buttonMinus)
    }
}
