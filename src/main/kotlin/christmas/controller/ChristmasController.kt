package christmas.controller

import christmas.constant.InputMessage
import christmas.constant.OutputMessage
import christmas.util.InputValidator
import christmas.view.InputView

class ChristmasController {

    fun run() {
        println(OutputMessage.WELCOME.toString())
        val day = inputDay()
    }

    private fun inputDay(): Int {
        while (true) {
            try {
                val day = InputView.input(InputMessage.DATE.toString())
                InputValidator.validateDay(day)
                return day.toInt()
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }
}