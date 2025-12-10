package christmas.domain.model

data class OrderItems(
    val items: List<OrderItem>
) {
    val totalAmount get() = items.sumOf { it.totalAmount }

    fun getByCategory(category: Category): List<OrderItem> {
        return items.filter { it.menu.category == category }
    }
}
