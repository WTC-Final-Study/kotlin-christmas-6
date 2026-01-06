package christmas.controller

import christmas.constant.message.ErrorMessage
import christmas.constant.message.InputMessage
import christmas.constant.message.OutputMessage
import christmas.model.Event
import christmas.service.EventService
import christmas.service.OrderService
import christmas.service.PriceCalculator
import christmas.util.InputValidator
import christmas.view.InputView
import christmas.view.OutputView

class ChristmasController {

    fun run() {
        println(OutputMessage.WELCOME.toString())
        val day = inputDay()
        inputOrder()
        val event = EventService.calculateEvent(day, OrderService.getOrders())
        printResult(day, event)
    }

    private fun inputDay(): Int {
        while (true) {
            try {
                val day = InputView.input(InputMessage.DATE.toString())
                InputValidator.validateDay(day)
                return day.toInt()
            } catch (e: IllegalArgumentException) {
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
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    private fun printResult(day: Int, event: Event) {
        val originalPrice = PriceCalculator.calculateOriginalPrice(OrderService.getOrders())
        val afterPrice = PriceCalculator.getAfterEventPrice(originalPrice, event)
        OutputView.printPreview(day)
        OutputView.printOrderList(OrderService.getOrders())
        OutputView.printOriginalPrice(originalPrice)
        OutputView.printGive(event)
        OutputView.printEvent(event)
        OutputView.printTotal(EventService.getTotalEventPrice(event))
        OutputView.printAfterEvent(afterPrice)
        OutputView.printBadge(EventService.getTotalEventPrice(event))
    }
}