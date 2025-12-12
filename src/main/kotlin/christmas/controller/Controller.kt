package christmas.controller

import christmas.constant.ErrorType
import christmas.domain.model.OrderResult
import christmas.domain.service.OrderService
import christmas.view.InputView
import christmas.view.OutputView
import java.time.LocalDate
import java.time.YearMonth

class Controller {
    private val CUR_YEAR_MONTH = YearMonth.of(2023, 12)
    private val orderService = OrderService()

    fun run() {
        val date = getVisitDay()
        val result = order(date)

        OutputView.displayResultPrompt(date, result)
    }

    private fun getVisitDay(): LocalDate {
        OutputView.displayVisitDatePrompt(CUR_YEAR_MONTH.monthValue)

        retryUntilValid {
            val input = InputView.read()
            return InputParser.parseDate(CUR_YEAR_MONTH, input)
        }
    }

    private fun order(date: LocalDate): OrderResult {
        OutputView.displayOrderPrompt()

        retryUntilValid {
            val input = InputView.read()
            val items = InputParser.parseOrder(input)
            return orderService.order(date, items)
        }
    }

    private inline fun <T> retryUntilValid(block: () -> T): T {
        while (true) {
            try {
                return block()
            } catch (e: IllegalArgumentException) {
                OutputView.displayError(e.message ?: ErrorType.UNKNOWN.toString())
            }
        }
    }
}
