package christmas.domain.model

data class Order(
    val menu: Menu,
    val quantity: Int
) {
    val totalAmount get() = menu.price * quantity
}
