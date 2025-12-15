package christmas.service

import christmas.constant.ErrorMessage
import java.time.DayOfWeek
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

    fun isBeforeChristmas(localDate: LocalDate): Boolean {
        val christmas = LocalDate.of(2023,12,25)
        return localDate.isBefore(christmas) || localDate.isEqual(christmas)
    }

    fun isWeekend(date: LocalDate): Boolean {
        val weekDayOfWalk = date.dayOfWeek
        return weekDayOfWalk > DayOfWeek.THURSDAY
    }

    fun isSpecialDay(date: LocalDate): Boolean {
        val day = date.dayOfMonth
        return day == 25 || date.dayOfWeek == DayOfWeek.SUNDAY
    }
}