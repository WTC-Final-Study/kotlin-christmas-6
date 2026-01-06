package christmas.constant.message

enum class ErrorMessage(val text: String) {
    INVALID_DAY("유효하지 않은 날짜입니다. 다시 입력해 주세요."),
    INVALID_ORDER("유효하지 않은 주문입니다. 다시 입력해 주세요.");

    override fun toString(): String {
        return "[ERROR] $text"
    }
}