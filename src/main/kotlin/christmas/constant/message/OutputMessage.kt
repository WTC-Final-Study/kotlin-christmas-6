package christmas.constant.message

enum class OutputMessage(val text: String) {
    WELCOME("안녕하세요! 우테코 식당 12월 이벤트 플래너입니다."),
    PREVIEW_TITLE("12월 %s일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!\n"),
    ORDER_LIST("<주문 메뉴>"),
    ORIGINAL_PRICE("<할인 전 총주문 금액>"),
    GIVE("<증정 메뉴>"),
    PROMOTION("<혜택 내역>"),
    CHRISTMAS("크리스마스 디데이 할인:"),
    WEEKDAY("평일 할인:"),
    WEEKEND("주말 할인:"),
    SPECIAL("특별 할인"),
    GIVE_EVENT("증정 이벤트:"),
    TOTAL("<총혜택 금액>"),
    EXPECT_PRICE("<할인 후 예상 결제 금액>"),
    BADGE("<12월 이벤트 배지>");

    override fun toString(): String {
        return text
    }
}