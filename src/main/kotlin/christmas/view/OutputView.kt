package christmas.view

import christmas.constant.message.OutputMessage
import christmas.model.Event
import christmas.model.Menu
import java.text.DecimalFormat

object OutputView {

    fun printError(error: String) {
        println(error)
    }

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

    fun printEvent(event: Event) {
        println()
        println(OutputMessage.PROMOTION.toString())
        if(event.christmas == 0 && event.give == 0 && event.weekday == 0
            && event.weekend == 0 && event.special == 0) {
            println("없음")
        } else {
            val decimal = DecimalFormat("#,###")
            if(event.christmas > 0) {
                println("${OutputMessage.CHRISTMAS} -${decimal.format(event.christmas)}원")
            }
            if(event.weekday > 0) {
                println("${OutputMessage.WEEKDAY} -${decimal.format(event.weekday)}원")
            }
            if(event.weekend > 0) {
                println("${OutputMessage.WEEKEND} -${decimal.format(event.weekend)}원")
            }
            if(event.special > 0) {
                println("${OutputMessage.SPECIAL} -${decimal.format(event.special)}원")
            }
            if(event.give > 0) {
                println("${OutputMessage.GIVE_EVENT} -${decimal.format(event.give)}원")
            }
        }
    }

    fun printTotal(totalPrice: Int) {
        println()
        println(OutputMessage.TOTAL.toString())
        val decimal = DecimalFormat("#,###")
        if(totalPrice == 0) {
            println("0원")
        } else {
            println("${decimal.format(totalPrice)}원")
        }
    }

    fun printAfterEvent(afterPrice: Int) {
        println()
        println(OutputMessage.EXPECT_PRICE.toString())
        val decimal = DecimalFormat("#,###")
        println("${decimal.format(afterPrice)}원")
    }

    fun printBadge(eventPrice: Int) {
        println()
        println(OutputMessage.BADGE.toString())
        when {
            eventPrice >= 20000 -> println("산타")
            eventPrice >= 10000 -> println("트리")
            eventPrice >= 5000 -> println("별")
            else -> println("없음")
        }
    }
}