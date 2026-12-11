package kz.ramazan.technest

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import kz.ramazan.technest.data.ShopStore
import kz.ramazan.technest.ui.CartFragment
import kz.ramazan.technest.ui.CatalogFragment
import kz.ramazan.technest.ui.FavoritesFragment
import kz.ramazan.technest.ui.HomeFragment
import kz.ramazan.technest.ui.ProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView
    private lateinit var toolbar: MaterialToolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toolbar = findViewById(R.id.toolbar)
        bottomNav = findViewById(R.id.bottomNav)

        setSupportActionBar(toolbar)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> open(HomeFragment(), "Главная")
                R.id.nav_catalog -> open(CatalogFragment(), "Каталог")
                R.id.nav_favorites -> open(FavoritesFragment(), "Избранное")
                R.id.nav_cart -> open(CartFragment(), "Корзина")
                R.id.nav_profile -> open(ProfileFragment(), "Профиль")
                else -> false
            }
        }

        if (savedInstanceState == null) {
            bottomNav.selectedItemId = R.id.nav_home
        }

        refreshBadges()
    }

    private fun open(fragment: Fragment, title: String): Boolean {
        supportActionBar?.title = title
        supportActionBar?.subtitle = "TechNest"
        supportFragmentManager.beginTransaction()
            .replace(R.id.mainContainer, fragment)
            .commit()
        return true
    }

    fun openCatalog() {
        bottomNav.selectedItemId = R.id.nav_catalog
    }

    fun refreshBadges() {
        val cartCount = ShopStore.cartItemCount()
        val favCount = ShopStore.favorites().size

        if (cartCount > 0) {
            bottomNav.getOrCreateBadge(R.id.nav_cart).number = cartCount
        } else {
            bottomNav.removeBadge(R.id.nav_cart)
        }

        if (favCount > 0) {
            bottomNav.getOrCreateBadge(R.id.nav_favorites).number = favCount
        } else {
            bottomNav.removeBadge(R.id.nav_favorites)
        }
    }
}
