package christmas.constant

import java.text.DecimalFormat

enum class OutputMessage(val text: String) {
    INPUT_MENU("주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)"),
    EVENT_PREVIEW("에 우테코 식당에 받을 이벤트 혜택 미리 보기!"),

    ORDER_LIST("<주문 메뉴>"),
    ORDER_PRICE_BEFORE_DISCOUNT("<할인 전 총주문 금액>"),
    ORDER_GIFT_TITLE("<증정 메뉴>"),
    ORDER_EVENT_TITLE("<혜택 내역>"),

    EVENT_CHRISTMAS("크리스마스 디데이 할인:"),
    EVENT_WEEKDAY("평일 할인:"),
    EVENT_WEEKEND("주말 할인:"),
    EVENT_SPECIAL("특별 할인:"),
    EVENT_GIFT("증정 이벤트:"),
    EVENT_BADGE("<12월 이벤트 배지>"),

    TOTAL_DISCOUNT_TITLE("<총혜택 금액>"),
    RESULT_PRICE_TITLE("<할인 후 예상 결제 금액>"),

    GREET("안녕하세요! 우테코 식당 12월 이벤트 플래너입니다."),
    INPUT_DAY("12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)");

    override fun toString(): String {
        return text
    }

    fun mergeDate(date: String): String {
        return "$date$text"
    }

    fun event(price: Int): String {
        val format = DecimalFormat("#,###")
        return "$text -${format.format(price)}원"
    }
}