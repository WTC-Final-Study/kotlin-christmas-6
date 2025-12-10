package christmas.constant

enum class ErrorType(val message: String) {

    INVALID_ORDER("유효하지 않은 주문입니다. 다시 입력해 주세요."),
    ORDER_LIMIT_EXCEEDED("최대 20개까지 주문할 수 있습니다. 다시 입력해 주세요. "),
    INVALID_DRINK_ONLY_ORDER("음료만 주문할 수 없습니다. 다시 입력해 주세요.");

    override fun toString(): String {
        return "[ERROR] $message"
    }
}
