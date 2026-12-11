package kz.ramazan.technest.model

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Int,
    val description: String,
    val featured: Boolean = false
)
