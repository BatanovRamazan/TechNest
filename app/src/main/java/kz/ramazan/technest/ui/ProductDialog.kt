package kz.ramazan.technest.ui

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ProductRepository
import kz.ramazan.technest.data.ShopStore
import java.text.NumberFormat
import java.util.Locale

class ProductDialog : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val product = ProductRepository.byId(requireArguments().getInt(ARG_ID))
            ?: error("Product not found")
        val view = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_product, null)

        view.findViewById<TextView>(R.id.detailIcon).text = product.name.take(1)
        view.findViewById<TextView>(R.id.detailName).text = product.name
        view.findViewById<TextView>(R.id.detailCategory).text = product.category
        view.findViewById<TextView>(R.id.detailPrice).text =
            NumberFormat.getNumberInstance(Locale("ru", "KZ")).format(product.price) + " ₸"
        view.findViewById<TextView>(R.id.detailDescription).text = product.description

        return AlertDialog.Builder(requireContext())
            .setView(view)
            .setNegativeButton("Закрыть", null)
            .setNeutralButton(
                if (ShopStore.isFavorite(product)) "Убрать из избранного" else "В избранное"
            ) { _, _ ->
                ShopStore.toggleFavorite(product)
            }
            .setPositiveButton("В корзину") { _, _ ->
                ShopStore.addToCart(product)
            }
            .create()
    }

    companion object {
        private const val ARG_ID = "id"
        fun newInstance(id: Int) = ProductDialog().apply {
            arguments = Bundle().apply { putInt(ARG_ID, id) }
        }
    }
}
