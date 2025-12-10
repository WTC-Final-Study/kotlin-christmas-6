package christmas.domain.model.event

import christmas.domain.model.Category
import christmas.domain.model.Menu
import christmas.domain.model.OrderItem
import java.time.LocalDate

class GiftEvent(
    private val startDate: LocalDate = LocalDate.of(2023, 12, 1),
    private val endDate: LocalDate = LocalDate.of(2023, 12, 31),
    private val gift: Menu = Menu(
        "샴페인", 25_000, Category.DRINK
    ),
    private val quantity: Int = 1,
    private val threshold: Int = 120_000
) {
    private val type = EventType.GIFT

    fun getGiftBenefit(date: LocalDate, orderItems: List<OrderItem>): Benefit? {
        if (!canApply(date)) return null

        val total = orderItems.sumOf { it.totalAmount }
        if (total < threshold) return null

        return Benefit.Gift(
            type = type,
            gift = gift,
            quantity = quantity
        )
    }

    private fun canApply(date: LocalDate): Boolean {
        return !date.isBefore(startDate) && !date.isAfter(endDate)
    }
}
