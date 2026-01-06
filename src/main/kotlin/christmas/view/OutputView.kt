package christmas.view

import christmas.constant.message.OutputMessage
import christmas.model.Event
import christmas.model.Menu
import java.text.DecimalFormat

object OutputView {

    fun printPreview(day: Int) {
        println(OutputMessage.PREVIEW_TITLE.toString().format(day))
    }

    fun printOrderList(orders: Map<Menu, Int>) {
        println(OutputMessage.ORDER_LIST.toString())
        orders.forEach { (menu, amount) ->
            println("${menu.name} ${amount}개")
        }
    }

    fun printOriginalPrice(price: Int) {
        println()
        val decimal = DecimalFormat("#,###")
        println(OutputMessage.ORIGINAL_PRICE.toString())
        println("${decimal.format(price)}원")
    }

    fun printGive(event: Event) {
        var result = "없음"
        if (event.give / 25000 >= 1) {
            result = "샴페인 ${event.give/25000}개"
        }
        println()
        println(OutputMessage.GIVE.toString())
        println(result)
    }
}