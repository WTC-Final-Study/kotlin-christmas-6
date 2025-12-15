package christmas.service

import christmas.constant.ErrorMessage
import christmas.model.Menu
import christmas.model.MenuList
import christmas.model.Order
import christmas.model.OrderList

object OrderService {

    fun parseOrder(inputOrder: String): OrderList {
        val result = mutableListOf<Order>()
        val list = inputOrder.split(",")
        list.forEach { orders ->
            val orderSplit = orders.split("-")
            val name = orderSplit[0]
            val quantity = orderSplit[1].toIntOrNull()
            require(quantity != null) { ErrorMessage.INVALID_ORDER.toString() }
            require(quantity >= 1) { ErrorMessage.INVALID_ORDER.toString() }

            val order = Order(name, quantity)
            result.add(order)
        }

        return OrderList(result)
    }

    fun validateOrder(orderList: OrderList) {
        val totalQuantity = orderList.getTotalQuantity()
        require(totalQuantity in 1..20) { ErrorMessage.INVALID_ORDER.toString() }
        val menuList = mutableSetOf<String>()
        orderList.list.forEach { order ->
            require(MenuList.get(order.name) != null) { ErrorMessage.INVALID_ORDER.toString() }
            require(!menuList.contains(order.name)) { ErrorMessage.INVALID_ORDER.toString() }
            menuList.add(order.name)
        }
    }

    fun calculateTotalPrice(orderList: OrderList): Int {
        var total = 0
        orderList.list.forEach { order ->
            total += MenuList.get(order.name)!!.price * order.quantity
        }
        return total
    }

    fun canGetGift(totalPrice: Int): Boolean {
        return totalPrice >= 120000
    }
}