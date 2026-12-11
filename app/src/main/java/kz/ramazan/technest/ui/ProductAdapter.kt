package kz.ramazan.technest.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ShopStore
import kz.ramazan.technest.model.Product
import java.text.NumberFormat
import java.util.Locale

class ProductAdapter(
    private var items: List<Product>,
    private val onOpen: (Product) -> Unit,
    private val onChanged: () -> Unit
) : RecyclerView.Adapter<ProductAdapter.VH>() {

    fun submit(newItems: List<Product>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return VH(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val product = items[position]
        holder.name.text = product.name
        holder.category.text = product.category
        holder.price.text = formatPrice(product.price)
        holder.icon.text = product.name.take(1).uppercase()
        holder.favorite.setImageResource(
            if (ShopStore.isFavorite(product))
                android.R.drawable.btn_star_big_on
            else
                android.R.drawable.btn_star_big_off
        )

        holder.itemView.setOnClickListener { onOpen(product) }

        holder.favorite.setOnClickListener {
            ShopStore.toggleFavorite(product)
            notifyItemChanged(position)
            onChanged()
        }

        holder.cart.setOnClickListener {
            ShopStore.addToCart(product)
            onChanged()
        }
    }

    private fun formatPrice(value: Int): String =
        NumberFormat.getNumberInstance(Locale("ru", "KZ")).format(value) + " ₸"

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val icon: TextView = view.findViewById(R.id.textProductIcon)
        val name: TextView = view.findViewById(R.id.textName)
        val category: TextView = view.findViewById(R.id.textCategory)
        val price: TextView = view.findViewById(R.id.textPrice)
        val favorite: ImageButton = view.findViewById(R.id.buttonFavorite)
        val cart: ImageButton = view.findViewById(R.id.buttonCart)
    }
}
