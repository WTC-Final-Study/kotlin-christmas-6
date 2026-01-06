package christmas.controller

import christmas.constant.message.InputMessage
import christmas.constant.message.OutputMessage
import christmas.service.OrderService
import christmas.util.InputValidator
import christmas.view.InputView

class ChristmasController {

    fun run() {
        println(OutputMessage.WELCOME.toString())
        val day = inputDay()
        inputOrder()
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

    private fun inputOrder() {
        while (true) {
            try {
                val order = InputView.input(InputMessage.ORDER.toString())
                InputValidator.validateOrder(order)
                return OrderService.checkOrder(order)
            } catch (e: Exception) {
                println(e.message)
            }
        }
    }
}