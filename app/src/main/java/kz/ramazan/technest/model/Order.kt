package kz.ramazan.technest.model

data class Order(
    val id: Int,
    val total: Int,
    val itemCount: Int,
    val createdAt: String
)
