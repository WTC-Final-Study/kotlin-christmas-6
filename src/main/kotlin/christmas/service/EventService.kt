package christmas.service

import christmas.model.Category
import christmas.model.Event
import christmas.model.EventCategory
import christmas.model.Menu
import christmas.model.MenuList
import christmas.model.Order
import java.time.LocalDate

object EventService {

    fun calculateEvent(
        isBeforeChristmas: Boolean,
        isWeekend: Boolean,
        isSpecialDay: Boolean,
        date: LocalDate,
        orderList: List<Order>
    ): List<Event> {
        val discount = mutableListOf<Event>()
        if(isBeforeChristmas) {
            discount.add(calculateChristmas(date))
        }
        discount.add(calculateDayEvent(isWeekend, orderList))
        if(isSpecialDay) discount.add(calculateSpecialEvent())
        return discount
    }

    fun calculateDiscountPrice(events: List<Event>, gift: Boolean): Int {
        var total = 0
        events.forEach { event ->
            total += event.discountPrice
        }
        if(gift) total +=25000
        return total
    }

    private fun calculateChristmas(date: LocalDate): Event {
        val day = date.dayOfMonth
        val discount = 1000 + (100 * day - 1)
        return Event(
            category = EventCategory.CHRISTMAS,
            discountPrice = discount
        )
    }

    private fun calculateDayEvent(isWeekend: Boolean, orderLists: List<Order>): Event {
        var total = 0
        if(isWeekend) {
            orderLists.forEach { order ->
                if(MenuList.get(order.name)!!.category == Category.MAIN) {
                    val quantity = order.quantity
                    total += quantity * 2023
                }
            }
            return Event(
                category = EventCategory.WEEKEND,
                discountPrice = total
            )
        }

        orderLists.forEach { order ->
            if(MenuList.get(order.name)!!.category == Category.DESERT) {
                val quantity = order.quantity
                total += quantity * 2023
            }
        }

        return Event(
            category = EventCategory.WEEKDAY,
            discountPrice = total
        )

    }

    private fun calculateSpecialEvent(): Event {
        return Event(
            category = EventCategory.SPECIAL,
            discountPrice = 1000
        )
    }
}