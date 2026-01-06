package christmas.constant.message

enum class OutputMessage(val text: String) {
    WELCOME("안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.");

    override fun toString(): String {
        return text
    }
}