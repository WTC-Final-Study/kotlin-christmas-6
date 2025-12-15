package christmas.view

import christmas.constant.OutputMessage
import christmas.model.Event
import christmas.model.EventCategory
import java.text.DecimalFormat

object OutputView {

    fun print(text: String) {
        println(text)
    }

    fun printPreview(date: String) {
        println(OutputMessage.EVENT_PREVIEW.mergeDate(date))
    }

    fun printTotalPrice(price: Int) {
        println(OutputMessage.ORDER_PRICE_BEFORE_DISCOUNT.toString())
        println("${price}원")
    }

    fun printCanGift(gift: Boolean) {
        println(OutputMessage.ORDER_GIFT_TITLE.toString())
        if(!gift) println("없음")
        else println("샴페인 1개")
    }

    fun printEvent(events: List<Event>, gift: Boolean) {
        println(OutputMessage.ORDER_EVENT_TITLE.toString())
        events.forEach { event ->
            when(event.category) {
                EventCategory.CHRISTMAS -> {
                    println(OutputMessage.EVENT_CHRISTMAS.event(event.discountPrice))
                }
                EventCategory.WEEKDAY -> {
                    println(OutputMessage.EVENT_WEEKDAY.event(event.discountPrice))
                }
                EventCategory.WEEKEND -> {
                    println(OutputMessage.EVENT_WEEKEND.event(event.discountPrice))
                }
                EventCategory.SPECIAL -> {
                    println(OutputMessage.EVENT_SPECIAL.event(event.discountPrice))
                }
            }
        }

        if(gift) {
            println(OutputMessage.EVENT_GIFT.event(25000))
        }
    }

    fun printTotalDiscount(value: Int) {
        println(OutputMessage.TOTAL_DISCOUNT_TITLE.toString())
        val format = DecimalFormat("#,###")
        println("-${format.format(value)}원")
    }

    fun printResultPrice(price: Int, discount: Int) {
        println(OutputMessage.RESULT_PRICE_TITLE.toString())
        val format = DecimalFormat("#,###")
        val value = price - discount
        println("-${format.format(value)}원")
        println(OutputMessage.EVENT_BADGE.toString())
        when {
            value >= 20000 -> {
                println("산타")
            }
            value >= 10000 -> {
                println("트리")
            }
            value >= 5000 -> {
                println("별")
            }
            else ->{
                println("없음")
            }
        }
    }
}