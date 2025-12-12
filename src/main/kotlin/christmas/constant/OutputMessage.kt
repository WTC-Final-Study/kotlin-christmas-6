package christmas.constant

enum class OutputMessage(val text: String) {
    VISIT_DATE_PROMPT("안녕하세요! 우테코 식당 %d월 이벤트 플래너입니다.\n%d월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)"),
    ORDER_PROMPT("주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)"),
    RESULT_TITLE("%d월 %d일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!"),
    RESULT_LABEL("<%s>"),
    BADGE_LABEL("<%d월 이벤트 배지>"),
    ITEM_QUANTITY("%s %d개"),
    AMOUNT_FORMAT("%,d원"),
    BENEFIT_FORMAT("%s: -%,d원"),
    DISCOUNT_AMOUNT_FORMAT("-%,d원");

    override fun toString(): String {
        return text
    }

    fun format(vararg args: Any): String {
        return text.format(*args)
    }
}
