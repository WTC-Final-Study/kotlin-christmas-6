package christmas.util

import christmas.constant.message.ErrorMessage

object InputValidator {

    fun validateDay(day: String) {
        require(day.toIntOrNull() != null) { ErrorMessage.INVALID_DAY.toString() }
        require(day.toInt() in 1..31) { ErrorMessage.INVALID_DAY.toString() }
    }

    fun validateOrder(order: String) {
        val orderMenus = order.split(",")
        require(orderMenus.all { it.contains("-") }) { ErrorMessage.INVALID_ORDER.toString() }
        var totalCount = 0
        orderMenus.forEach {
            require(it.split("-").last().toIntOrNull() != null) { ErrorMessage.INVALID_ORDER.toString() }
            require(it.split("-").last().toInt() > 0) { ErrorMessage.INVALID_ORDER.toString() }
            totalCount += it.split("-").last().toInt()
        }
        require(totalCount in 1..20) { ErrorMessage.INVALID_ORDER.toString() }
    }
}