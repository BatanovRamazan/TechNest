package kz.ramazan.technest.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kz.ramazan.technest.MainActivity
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ProductRepository

class CatalogFragment : Fragment(R.layout.fragment_catalog) {

    private lateinit var adapter: ProductAdapter
    private var category = "Все"
    private var query = ""

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ProductAdapter(
            ProductRepository.products,
            onOpen = { ProductDialog.newInstance(it.id).show(parentFragmentManager, "product") },
            onChanged = { (activity as? MainActivity)?.refreshBadges() }
        )

        view.findViewById<RecyclerView>(R.id.recyclerCatalog).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@CatalogFragment.adapter
        }

        val categories = view.findViewById<LinearLayout>(R.id.categoryContainer)
        ProductRepository.categories.forEach { cat ->
            val button = MaterialButton(
                requireContext(),
                null,
                com.google.android.material.R.attr.materialButtonOutlinedStyle
            ).apply {
                text = cat
                isAllCaps = false
                setOnClickListener {
                    category = cat
                    applyFilter(view)
                }
            }
            categories.addView(button)
        }

        view.findViewById<TextInputEditText>(R.id.editSearch)
            .addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    query = s?.toString().orEmpty()
                    applyFilter(view)
                }
                override fun afterTextChanged(s: Editable?) {}
            })

        applyFilter(view)
    }

    private fun applyFilter(view: View) {
        val filtered = ProductRepository.products.filter { product ->
            (category == "Все" || product.category == category) &&
                (query.isBlank() ||
                    product.name.contains(query, ignoreCase = true) ||
                    product.category.contains(query, ignoreCase = true))
        }
        adapter.submit(filtered)
        view.findViewById<TextView>(R.id.textResultCount).text =
            "Найдено товаров: ${filtered.size}"
    }
}
