package christmas.util

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows

class InputValidatorTest {

    @Test
    fun `날짜를 문자로 입력하면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "ds"
            InputValidator.validateDay(input)
        }
    }

    @Test
    fun `날짜가 1 ~ 31 범위가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "50"
            InputValidator.validateDay(input)
        }
    }

    @Test
    fun `날짜를 1 ~ 31 범위 안으로 입력하면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "6"
            InputValidator.validateDay(input)
        }
    }

    @Test
    fun `주문이 잘못된 형식으로 입력되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "해산물파스타2,레드와인3"
            InputValidator.validateOrder(input)
        }
    }

    @Test
    fun `메뉴 개수가 숫자로 입력되지 않으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "해산물파스타-ㅇ,레드와인-2"
            InputValidator.validateOrder(input)
        }
    }

    @Test
    fun `메뉴 개수가 1개 미만이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "해산물파스타-0,레드와인-1"
            InputValidator.validateOrder(input)
        }
    }

    @Test
    fun `메뉴 개수가 20개를 초과하면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "해산물파스타-10,레드와인-34"
            InputValidator.validateOrder(input)
        }
    }
}