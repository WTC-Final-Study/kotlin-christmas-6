package christmas.view

import christmas.constant.OutputMessage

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
}