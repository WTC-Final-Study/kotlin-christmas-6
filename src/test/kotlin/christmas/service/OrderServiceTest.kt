package christmas.service

import christmas.util.InputValidator
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import org.mockito.internal.matchers.Or

class OrderServiceTest {


    @Test
    fun `존재하지 않는 메뉴가 포함되어 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "라면-3,소주-4"
            OrderService.checkOrder(input)
        }
    }

    @Test
    fun `음료수만 시키면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            val input = "제로콜라-1,레드와인-3"
            OrderService.checkOrder(input)
        }
    }

    @Test
    fun `정상적으로 주문하면 예외가 발생하지 않는다`() {
        assertDoesNotThrow {
            val input = "제로콜라-1,레드와인-3,크리스마스파스타-1"
            OrderService.checkOrder(input)
        }
    }
}