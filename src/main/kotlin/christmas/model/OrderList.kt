package christmas.model

data class OrderList(
    val list: List<Order>
) {
    fun getTotalQuantity(): Int = list.sumOf { it.quantity }
}
