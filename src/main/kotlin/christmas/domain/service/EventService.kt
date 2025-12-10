package christmas.domain.service

import christmas.domain.model.OrderItem
import christmas.domain.model.OrderItems
import christmas.domain.model.event.Benefit
import christmas.domain.model.event.BenefitResult
import christmas.domain.model.event.ChristmasDDayEvent
import christmas.domain.model.event.GiftEvent
import christmas.domain.model.event.SpecialEvent
import christmas.domain.model.event.WeekDaysEvent
import christmas.domain.model.event.WeekendEvent
import java.time.LocalDate

class EventService(
    private val threshold: Int = 120_000,
    private val christmasDDayEvent: ChristmasDDayEvent = ChristmasDDayEvent(),
    private val weekDaysEvent: WeekDaysEvent = WeekDaysEvent(),
    private val weekendEvent: WeekendEvent = WeekendEvent(),
    private val specialEvent: SpecialEvent = SpecialEvent(),
    private val giftEvent: GiftEvent = GiftEvent()
) {

    fun getBenefits(date: LocalDate, orderItems: OrderItems): BenefitResult {
        if (!canApply(orderItems.totalAmount)) return BenefitResult(emptyList())

        val benefits = mutableListOf<Benefit>()
        christmasDDayEvent.getDDayDiscount(date)?.let { benefits.add(it) }
        weekDaysEvent.getWeekDaysDiscount(date, orderItems)?.let { benefits.add(it) }
        weekendEvent.getWeekendDiscount(date, orderItems)?.let { benefits.add(it) }
        specialEvent.getSpecialDiscount(date)?.let { benefits.add(it) }
        giftEvent.getGiftBenefit(date, orderItems.totalAmount)?.let { benefits.add(it) }

        return BenefitResult(benefits)
    }

    fun canApply(total: Int): Boolean {
        return total >= threshold
    }
}
