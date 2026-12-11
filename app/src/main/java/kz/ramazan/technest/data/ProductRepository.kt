package kz.ramazan.technest.data

import kz.ramazan.technest.model.Product

object ProductRepository {

    val products = listOf(
        Product(1, "Sony WH-1000XM6", "Наушники", 199990, "Флагманские беспроводные наушники с активным шумоподавлением.", true),
        Product(2, "Samsung Galaxy S26", "Смартфоны", 489990, "Мощный смартфон с ярким AMOLED-дисплеем и современными камерами.", true),
        Product(3, "ASUS Zenbook 14", "Ноутбуки", 649990, "Лёгкий ноутбук для учёбы, работы и путешествий.", true),
        Product(4, "Sony SRS-XG300", "Аудио", 159990, "Портативная Bluetooth-колонка с насыщенным звуком."),
        Product(5, "Samsung Galaxy Tab S11", "Планшеты", 419990, "Планшет для мультимедиа, заметок и продуктивной работы."),
        Product(6, "ASUS ROG Strix G16", "Ноутбуки", 929990, "Игровой ноутбук с производительной графикой и высокой частотой экрана."),
        Product(7, "Ajazz AK820 Pro", "Аксессуары", 34990, "Компактная механическая клавиатура с приятным ходом клавиш."),
        Product(8, "Attack Shark X3", "Аксессуары", 19990, "Лёгкая беспроводная игровая мышь."),
        Product(9, "Samsung Galaxy Buds 4 Pro", "Наушники", 129990, "Компактные TWS-наушники с шумоподавлением."),
        Product(10, "Sony ZV-E10 II", "Камеры", 529990, "Камера для видео, путешествий и создания контента."),
        Product(11, "ASUS ProArt PA278QV", "Мониторы", 219990, "27-дюймовый монитор для дизайна и работы с контентом."),
        Product(12, "Samsung T7 Shield 2TB", "Накопители", 109990, "Защищённый внешний SSD для быстрых переносов файлов.")
    )

    val categories: List<String>
        get() = listOf("Все") + products.map { it.category }.distinct()

    fun byId(id: Int): Product? = products.find { it.id == id }
}
