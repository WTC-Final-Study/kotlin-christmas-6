package christmas.domain.model

data class OrderItem(
    val menu: Menu,
    val quantity: Int
) {
    val totalAmount get() = menu.price * quantity
}
