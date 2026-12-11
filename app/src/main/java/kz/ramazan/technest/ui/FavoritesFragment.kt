package kz.ramazan.technest.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kz.ramazan.technest.MainActivity
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ShopStore

class FavoritesFragment : Fragment(R.layout.fragment_favorites) {

    private lateinit var adapter: ProductAdapter
    private lateinit var empty: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        empty = view.findViewById(R.id.textEmpty)
        adapter = ProductAdapter(
            ShopStore.favorites(),
            onOpen = { ProductDialog.newInstance(it.id).show(parentFragmentManager, "product") },
            onChanged = {
                refresh()
                (activity as? MainActivity)?.refreshBadges()
            }
        )

        view.findViewById<RecyclerView>(R.id.recyclerFavorites).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FavoritesFragment.adapter
        }

        refresh()
    }

    override fun onResume() {
        super.onResume()
        if (::adapter.isInitialized) refresh()
    }

    private fun refresh() {
        val data = ShopStore.favorites()
        adapter.submit(data)
        empty.isVisible = data.isEmpty()
    }
}
