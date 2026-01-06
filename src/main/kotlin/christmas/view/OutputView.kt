package christmas.view

import christmas.constant.message.OutputMessage
import christmas.model.Menu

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
}