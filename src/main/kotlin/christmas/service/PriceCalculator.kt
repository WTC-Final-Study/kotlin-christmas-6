package christmas.service

import christmas.model.Menu

object PriceCalculator {

    fun calculateOriginalPrice(orders: Map<Menu, Int>): Int {
        var totalPrice = 0
        orders.forEach { (menu, amount) ->
            val pricePerAmount = menu.price
            totalPrice += pricePerAmount * amount
        }
        return totalPrice
    }
}