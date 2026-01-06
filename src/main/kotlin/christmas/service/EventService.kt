package christmas.service

import christmas.constant.Category
import christmas.model.Event
import christmas.model.Menu
import java.time.DayOfWeek
import java.time.LocalDate

object EventService {

    fun calculateEvent(day: Int, orders: Map<Menu, Int>): Event {
        val christmasEvent = calcChristmasEvent(day)
        val weekdayEvent = calcWeekdayEvent(day, orders)
        val weekendEvent = calcWeekendEvent(day, orders)
        val specialEvent = calcSpecialEvent(day)
        val giveEvent = calcGiveEvent(orders)
        return Event(christmasEvent, weekdayEvent, weekendEvent, specialEvent, giveEvent)
    }

    fun getTotalEventPrice(event: Event): Int {
        var total = 0
        total += event.christmas
        total += event.give
        total += event.weekday
        total += event.weekend
        total += event.special
        return total
    }

    private fun calcChristmasEvent(day: Int): Int {
        if (day > 25) return 0
        val default = 1000
        val discount = 100 * (day - 1)
        return default + discount
    }

    private fun calcWeekdayEvent(day: Int, orders: Map<Menu, Int>): Int {
        if (getWeekOfDay(day) in DayOfWeek.FRIDAY..DayOfWeek.SATURDAY) return 0
        var totalEvent = 0
        orders.forEach { (menu, amount) ->
            if (menu.category == Category.DESERT) {
                totalEvent += 2023 * amount
            }
        }
        return totalEvent
    }

    // 금~토
    private fun calcWeekendEvent(day: Int, orders: Map<Menu, Int>): Int {
        if (getWeekOfDay(day) in DayOfWeek.FRIDAY..DayOfWeek.SATURDAY) {
            var totalEvent = 0
            orders.forEach { (menu, amount) ->
                if (menu.category == Category.MAIN) {
                    totalEvent += 2023 * amount
                }
            }
            return totalEvent
        }
        return 0
    }

    private fun calcSpecialEvent(day: Int): Int {
        if(getWeekOfDay(day) == DayOfWeek.SUNDAY || day == 25) return 1000
        return 0
    }

    private fun calcGiveEvent(orders: Map<Menu, Int>): Int {
        var totalPrice = 0
        orders.forEach { (menu,amount) ->
            totalPrice += menu.price * amount
        }
        if(totalPrice > 120000) return 25000
        return 0
    }

    private fun getWeekOfDay(day: Int): DayOfWeek {
        val date = LocalDate.of(2023, 12, day)
        return date.dayOfWeek
    }
}