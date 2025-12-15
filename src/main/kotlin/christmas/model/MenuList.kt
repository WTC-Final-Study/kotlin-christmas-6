package christmas.model

object MenuList {
    private val menus = listOf(
        Menu("양송이수프", 6_000, Category.APPETIZER),
        Menu("타파스", 5_500, Category.APPETIZER),
        Menu("시저샐러드", 8_000, Category.APPETIZER),

        Menu("티본스테이크", 55_000, Category.MAIN),
        Menu("바비큐립", 54_000, Category.MAIN),
        Menu("해산물파스타", 35_000, Category.MAIN),
        Menu("크리스마스파스타", 25_000, Category.MAIN),

        Menu("초코케이크", 15_000, Category.DESERT),
        Menu("아이스크림", 5_000, Category.DESERT),

        Menu("제로콜라", 3_000, Category.DRINK),
        Menu("레드와인", 60_000, Category.DRINK),
        Menu("샴페인", 25_000, Category.DRINK)
    )

    fun get(name: String): Menu? {
        return menus.find {it.name == name}
    }
}
