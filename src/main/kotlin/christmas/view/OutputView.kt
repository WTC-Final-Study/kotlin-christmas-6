package christmas.view

import christmas.constant.OutputMessage
import christmas.domain.model.OrderItem
import christmas.domain.model.OrderResult
import christmas.domain.model.event.Badge
import christmas.domain.model.event.BenefitResult
import java.time.LocalDate

object OutputView {

    fun displayVisitDatePrompt(month: Int) {
        println(OutputMessage.VISIT_DATE_PROMPT.format(month, month))
    }

    fun displayOrderPrompt() {
        println(OutputMessage.ORDER_PROMPT)
    }

    fun displayResultPrompt(date: LocalDate, result: OrderResult) {
        displayTitle(date)
        displayOrderMenu(result.orderItems.items)

        println(OutputMessage.RESULT_LABEL.format("할인 전 총주문 금액"))
        println(OutputMessage.AMOUNT_FORMAT.format(result.totalAmount))

        displayBenefit(result.benefits)

        println(OutputMessage.RESULT_LABEL.format("할인 후 예상 결제 금액"))
        println(OutputMessage.AMOUNT_FORMAT.format(result.amountToPay))

        displayBadge(date, result.benefits.badge)
    }

    private fun displayTitle(date: LocalDate) {
        println(OutputMessage.RESULT_TITLE.format(date.monthValue, date.dayOfMonth))
    }

    private fun displayOrderMenu(items: List<OrderItem>) {
        println(OutputMessage.RESULT_LABEL.format("주문 메뉴"))
        for (item in items) {
            println(OutputMessage.ITEM_QUANTITY.format(item.menu.name, item.quantity))
        }
    }


    private fun displayBenefit(benefit: BenefitResult) {
        displayGift(benefit)

        println(OutputMessage.RESULT_LABEL.format("혜택 내역"))
        if(benefit.benefits.isEmpty()){
            println("없음")
        }else{
            benefit.benefits.forEach {
                println(OutputMessage.BENEFIT_FORMAT.format(it.type.title, it.discountAmount))
            }
        }

        println(OutputMessage.RESULT_LABEL.format("총혜택 금액"))
        println(OutputMessage.DISCOUNT_AMOUNT_FORMAT.format(benefit.totalDiscount))
    }

    private fun displayGift(benefit: BenefitResult) {
        println(OutputMessage.RESULT_LABEL.format("증정 메뉴"))
        val gift = benefit.gift
        if (gift == null) {
            println("없음")
            return
        }

        println(OutputMessage.ITEM_QUANTITY.format(gift.gift.name, gift.quantity))
        return
    }

    private fun displayBadge(date: LocalDate, badge: Badge) {
        println(OutputMessage.BADGE_LABEL.format(date.monthValue))

        if (badge == Badge.NONE) {
            println("없음")
            return
        }
        println(badge.label)
    }

    fun displayError(message: String) {
        println(message)
    }
}
