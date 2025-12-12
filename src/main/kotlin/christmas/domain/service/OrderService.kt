package christmas.domain.service

import christmas.constant.ErrorType
import christmas.domain.model.Category
import christmas.domain.model.MenuBoard
import christmas.domain.model.OrderItem
import christmas.domain.model.OrderItems
import christmas.domain.model.OrderResult
import java.time.LocalDate

class OrderService(
    private val menuBoard: MenuBoard = MenuBoard,
    private val eventService: EventService = EventService()
) {
    fun order(date: LocalDate, items: Map<String, Int>): OrderResult {
        val orderItems = items.toOrderItems()
        val benefits = eventService.getBenefits(date, orderItems)

        return OrderResult(orderItems, benefits)
    }

    private fun Map<String, Int>.toOrderItems(): OrderItems {
        validateQuantity(this)

        val items = this.map { (name, quantity) ->
            val menu = requireNotNull(menuBoard.find(name)) { ErrorType.INVALID_ORDER }
            OrderItem(menu, quantity)
        }
        require(!items.all { it.menu.category == Category.DRINK }) { ErrorType.INVALID_DRINK_ONLY_ORDER }

        return OrderItems(items)
    }

    private fun validateQuantity(items: Map<String, Int>) {
        require(items.all { it.value > 0 }) { ErrorType.INVALID_ORDER }
        require(items.values.sum() <= 20) { ErrorType.ORDER_LIMIT_EXCEEDED }
    }
}
