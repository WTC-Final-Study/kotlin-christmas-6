package christmas.domain.model.event

data class BenefitResult(
    val benefits: List<Benefit> = emptyList()
) {
    val totalDiscount get() = benefits.sumOf { it.discountAmount }
    val badge get() = Badge.getBadge(totalDiscount)
    val gift: Benefit.Gift?
        get() = benefits.find { it is Benefit.Gift } as? Benefit.Gift
}
