package christmas.service

import christmas.model.Event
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

    fun getAfterEventPrice(originalPrice: Int, event: Event): Int {
        var totalEvent = 0
        totalEvent += event.christmas
        totalEvent += event.weekend
        totalEvent += event.weekday
        totalEvent += event.special
        return originalPrice - totalEvent

    }
}