package christmas.view

import christmas.constant.OutputMessage

object OutputView {

    fun print(text: String) {
        println(text)
    }

    fun printPreview(date: String) {
        println(OutputMessage.EVENT_PREVIEW.mergeDate(date))
    }
}