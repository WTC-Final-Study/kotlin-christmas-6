package christmas.service

import christmas.model.Event
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class EventServiceTest {

    @Test
    fun `25일일 경우 크리스마스 할인이 3400원 적용된다`() {
        OrderService.checkOrder("티본스테이크-1,바비큐립-1,초코케이크-2,제로콜라-1")
        val expect = Event(3400,0,0,0,0)
        val christmas = EventService.calculateEvent(25, OrderService.getOrders())
        assertEquals(expect.christmas, christmas.christmas)
    }

    @Test
    fun `평일 할인 계산`() {
        OrderService.checkOrder("티본스테이크-1,바비큐립-1,초코케이크-2,제로콜라-1")
        var expect = Event(0,4046,0,0,0)
        val test = EventService.calculateEvent(13, OrderService.getOrders())
        assertEquals(expect.weekday, test.weekday)
    }

    @Test
    fun `주말 할인 계산`() {
        OrderService.checkOrder("티본스테이크-1,바비큐립-1,초코케이크-2,제로콜라-1")
        var expect = Event(0,4046,4046,0,0)
        val test = EventService.calculateEvent(15, OrderService.getOrders())
        assertEquals(expect.weekend, test.weekend)
    }

    @Test
    fun `특별 할인 계산`() {
        OrderService.checkOrder("티본스테이크-1,바비큐립-1,초코케이크-2,제로콜라-1")
        var expect = Event(0,4046,4046,1000,0)
        val test = EventService.calculateEvent(24, OrderService.getOrders())
        assertEquals(expect.special, test.special)
    }

    @Test
    fun `증정 이벤트 계산`() {
        OrderService.checkOrder("티본스테이크-3,바비큐립-1,초코케이크-2,제로콜라-1")
        var expect = Event(0,4046,4046,1000,25000)
        val test = EventService.calculateEvent(24, OrderService.getOrders())
        assertEquals(expect.give, test.give)
    }
}