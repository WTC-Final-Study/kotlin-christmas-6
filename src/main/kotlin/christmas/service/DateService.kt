package christmas.service

import christmas.constant.ErrorMessage
import java.time.LocalDate
import java.time.format.DateTimeFormatter

object DateService {

    fun validateInputDay(inputDay: String): Int {
        val dayNumber = inputDay.toIntOrNull()
        require(dayNumber != null) { ErrorMessage.INVALID_DAY.toString() }
        require(dayNumber in 1..31) { ErrorMessage.INVALID_DAY.toString() }
        return dayNumber
    }

    fun parseLocalDate(day: Int): LocalDate {
        return LocalDate.of(2023, 12, day)
    }

    fun formatMMDD(date: LocalDate): String {
        val formatter = DateTimeFormatter.ofPattern("MM월 d일")
        return date.format(formatter)
    }
}