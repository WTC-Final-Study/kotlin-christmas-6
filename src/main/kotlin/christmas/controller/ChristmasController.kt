package christmas.controller

import christmas.constant.ErrorMessage
import christmas.model.OrderList
import christmas.service.DateService
import christmas.view.InputView
import christmas.view.OutputView

class ChristmasController {
    fun run() {
        val day = getDay()
        val orderList = getMenu()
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

    private fun getMenu(): OrderList {
        while(true) {
            try{
                val inputMenu = InputView.inputMenu()
            }catch(e: IllegalArgumentException) {

            }
        }
    }
}