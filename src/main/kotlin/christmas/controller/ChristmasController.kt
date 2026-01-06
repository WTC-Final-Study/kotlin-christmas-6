package christmas.controller

import christmas.constant.InputMessage
import christmas.constant.OutputMessage
import christmas.view.InputView

class ChristmasController {

    fun run() {
        inputDay()
    }

    private fun inputDay(): String {
        println(OutputMessage.WELCOME.toString())
        val day = InputView.input(InputMessage.DATE.toString())
        return day
    }
}