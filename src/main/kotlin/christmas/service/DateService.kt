package christmas.service

import christmas.constant.ErrorMessage

object DateService {

    fun validateInputDay(inputDay: String): Int {
        val dayNumber = inputDay.toIntOrNull()
        require(dayNumber != null) { ErrorMessage.INVALID_DAY.toString() }
        require(dayNumber in 1..31) { ErrorMessage.INVALID_DAY.toString() }
        return dayNumber
    }
}