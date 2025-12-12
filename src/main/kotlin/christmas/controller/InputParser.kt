package christmas.controller

import christmas.constant.ErrorType
import java.time.LocalDate
import java.time.YearMonth

object InputParser {
    private val ORDER_REGEX = Regex("^([가-힣A-Za-z0-9]+-\\d+)(,[가-힣A-Za-z0-9]+-\\d+)*$")
    fun parseDate(cur: YearMonth,input: String): LocalDate {
        require(input.isNotBlank()) { ErrorType.INVALID_DATE }
        val date = requireNotNull(input.toIntOrNull()) { ErrorType.INVALID_DATE }

        val firstDay = 1
        val endDate = cur.lengthOfMonth()

        require(date in firstDay..endDate) { ErrorType.INVALID_DATE }

        return LocalDate.of(cur.year, cur.monthValue, date)
    }

    fun parseOrder(input: String): Map<String, Int> {
        require(input.isNotBlank()) { ErrorType.INVALID_ORDER }
        val cleaned = input.replace(" ", "")
        require(cleaned.matches(ORDER_REGEX)) { ErrorType.INVALID_ORDER }

        val items = cleaned.split(",")

        val result = items.associate { item ->
            val (name, quantityStr) = item.split("-")

            val quantity = requireNotNull(quantityStr.toIntOrNull()) { ErrorType.INVALID_ORDER }
            name to quantity
        }
        require(items.size == result.size) { ErrorType.INVALID_ORDER }

        return result
    }
}
