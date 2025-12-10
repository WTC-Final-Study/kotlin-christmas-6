package christmas.domain.model.event

import christmas.domain.model.Category
import christmas.domain.model.OrderItem
import java.time.DayOfWeek
import java.time.LocalDate

class WeekDaysEvent(
    private val startDate: LocalDate = LocalDate.of(2023, 12, 1),
    private val endDate: LocalDate = LocalDate.of(2023, 12, 31),
    private val discountDays: List<DayOfWeek> = listOf(
        DayOfWeek.SUNDAY, DayOfWeek.MONDAY,
        DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY,
        DayOfWeek.THURSDAY,
    ),
    private val targetCategory: Category = Category.DESSERT,
    private val discountPerUnit: Int = 2_023
) {
    private val type = EventType.WEEKDAYS

    fun getWeekDaysDiscount(date: LocalDate, orderedItems: List<OrderItem>): Benefit? {
        if (!canApply(date)) return null
        val targets = orderedItems.filter { it.menu.category == targetCategory }
        if (targets.isEmpty()) return null

        return Benefit.Discount(
            type = type,
            discountAmount = discountPerUnit * targets.sumOf { it.quantity }
        )
    }

    private fun canApply(date: LocalDate): Boolean {
        return !date.isBefore(startDate)
                && !date.isAfter(endDate)
                && discountDays.contains(date.dayOfWeek)
    }
}
