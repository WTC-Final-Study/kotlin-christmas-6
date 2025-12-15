package christmas.controller

import christmas.constant.ErrorMessage
import christmas.constant.OutputMessage
import christmas.model.OrderList
import christmas.service.DateService
import christmas.service.OrderService
import christmas.view.InputView
import christmas.view.OutputView

class ChristmasController {
    fun run() {
        val day = getDay()
        val localDate = DateService.parseLocalDate(day)
        val orderList = getOrder()
        OutputView.printPreview(DateService.formatMMDD(localDate))
        printOrderList(orderList)
        val price = printTotalPrice(orderList)
        printGift(price)
    }

    private fun getDay(): Int {
        while(true) {
            try {
                val inputDay = InputView.inputDay()
                val day = DateService.validateInputDay(inputDay)
                return day
            }catch(e: IllegalArgumentException) {
                OutputView.print(ErrorMessage.INVALID_DAY.toString())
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
                OutputView.print(ErrorMessage.INVALID_ORDER.toString())
            }
        }
    }

    private fun printOrderList(orderList: OrderList) {
        println(OutputMessage.ORDER_LIST.toString())
        orderList.list.forEach { order ->
            println("${order.name} ${order.quantity}개")
        }
    }

    private fun printTotalPrice(orderList: OrderList): Int {
        val price = OrderService.calculateTotalPrice(orderList)
        OutputView.printTotalPrice(price)
        return price
    }

    private fun printGift(totalPrice: Int) {
        val gift = OrderService.canGetGift(totalPrice)
        OutputView.printCanGift(gift)
    }
}