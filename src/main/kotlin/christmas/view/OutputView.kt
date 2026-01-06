package christmas.view

import christmas.constant.message.OutputMessage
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
}