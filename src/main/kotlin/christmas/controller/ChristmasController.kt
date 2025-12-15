package christmas.controller

import christmas.constant.ErrorMessage
import christmas.model.OrderList
import christmas.service.DateService
import christmas.service.OrderService
import christmas.view.InputView
import christmas.view.OutputView

class ChristmasController {
    fun run() {
        val day = getDay()
        val orderList = getOrder()
    }

    private fun getDay(): Int {
        while(true) {
            try {
                val inputDay = InputView.inputDay()
                val day = DateService.validateInputDay(inputDay)
                return day
            }catch(e: IllegalArgumentException) {
                OutputView.printError(ErrorMessage.INVALID_DAY.toString())
            }
        }
    }

    private fun getOrder(): OrderList {
        while(true) {
            try{
                val inputOrder = InputView.inputMenu()
                val orderList = OrderService.parseOrder(inputOrder)
                OrderService.validateOrder(orderList)
                return orderList
            }catch(e: IllegalArgumentException) {
                OutputView.printError(ErrorMessage.INVALID_ORDER.toString())
            }
        }
    }
}