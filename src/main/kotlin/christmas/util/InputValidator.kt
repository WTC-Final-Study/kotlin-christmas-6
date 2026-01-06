package christmas.util

import christmas.constant.message.ErrorMessage

object InputValidator {

    fun validateDay(day: String) {
        require(day.toIntOrNull() != null) { ErrorMessage.INVALID_DAY.toString() }
        require(day.toInt() in 1..31) { ErrorMessage.INVALID_DAY.toString() }
    }
}