package christmas.domain.model

import christmas.domain.model.event.BenefitResult

data class OrderResult(
    val orderItems: OrderItems,
    val benefits: BenefitResult
) {
    val totalAmount
        get() = orderItems.totalAmount + (benefits.gift?.discountAmount ?: 0)

    val amountToPay
        get() = totalAmount - benefits.totalDiscount
}
