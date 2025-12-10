package christmas.domain.model.event

import java.time.LocalDate
import java.time.temporal.ChronoUnit

class ChristmasDDayEvent(
    private val startDate: LocalDate = LocalDate.of(2023, 12, 1),
    private val endDate: LocalDate = LocalDate.of(2023, 12, 25),
    private val baseDiscount: Int = 1_000,
    private val step: Int = 100
) {
    private val type = EventType.CHRISTMAS

    fun getDDayDiscount(date: LocalDate): Benefit? {
        if (!canApply(date)) return null
        val diff = calculateDateDiff(date)

        return Benefit.Discount(
            type = type,
            discountAmount = baseDiscount + step * diff
        )
    }

    private fun canApply(date: LocalDate): Boolean {
        return !date.isBefore(startDate) && !date.isAfter(endDate)
    }

    private fun calculateDateDiff(date: LocalDate): Int {
        return startDate.until(date, ChronoUnit.DAYS).toInt()
    }
}
