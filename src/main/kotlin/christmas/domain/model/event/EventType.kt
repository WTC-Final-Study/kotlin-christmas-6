package christmas.domain.model.event

enum class EventType(val title: String) {
    CHRISTMAS("크리스마스 디데이 할인"),
    WEEKDAYS("평일 할인"),
    WEEKEND("주말 할인"),
    SPECIAL("특별 할인"),
    GIFT("증정 이벤트")
}
