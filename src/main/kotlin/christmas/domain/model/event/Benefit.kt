package christmas.domain.model.event

import christmas.domain.model.event.EventType
import christmas.domain.model.Menu

sealed class Benefit {
    abstract val type: EventType
    abstract val discountAmount: Int

    data class Discount(
        override val type: EventType,
        override val discountAmount: Int
    ) : Benefit()

    data class Gift(
        override val type: EventType,
        val gift: Menu,
        val quantity: Int
    ) : Benefit() {
        override val discountAmount: Int get() = gift.price * quantity
    }
}
