package kz.ramazan.technest.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kz.ramazan.technest.MainActivity
import kz.ramazan.technest.R
import kz.ramazan.technest.data.ProductRepository

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerFeatured)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = ProductAdapter(
            ProductRepository.products.filter { it.featured },
            onOpen = { ProductDialog.newInstance(it.id).show(parentFragmentManager, "product") },
            onChanged = { (activity as? MainActivity)?.refreshBadges() }
        )

        view.findViewById<Button>(R.id.buttonOpenCatalog).setOnClickListener {
            (activity as? MainActivity)?.openCatalog()
        }
    }
}
