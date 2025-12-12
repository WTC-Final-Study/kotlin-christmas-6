package christmas.domain.model.event

import java.time.LocalDate

class SpecialEvent(
    private val discountDates: List<LocalDate> = listOf(
        LocalDate.of(2023, 12, 3),
        LocalDate.of(2023, 12, 10),
        LocalDate.of(2023, 12, 17),
        LocalDate.of(2023, 12, 24),
        LocalDate.of(2023, 12, 25),
        LocalDate.of(2023, 12, 31),
    ),
    private val discount: Int = 1_000
) {
    private val type = EventType.SPECIAL

    fun getSpecialDiscount(date: LocalDate): Benefit? {
        if (!canApply(date)) return null

        return Benefit.Discount(
            type = type,
            discountAmount = discount
        )
    }

    private fun canApply(date: LocalDate): Boolean {
        return discountDates.contains(date)
    }
}
