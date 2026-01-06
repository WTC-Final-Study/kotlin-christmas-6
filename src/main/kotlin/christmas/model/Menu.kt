package christmas.model

import christmas.constant.Category

data class Menu(
    val category: Category,
    val name: String,
    val price: Int
)
