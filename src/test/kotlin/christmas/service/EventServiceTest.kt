package christmas.service

import christmas.model.Event
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class EventServiceTest {

    @Test
    fun `25일일 경우 크리스마스 할인이 3400원 적용된다`() {
        val expect = Event(3400,0,0,0,0)
        val christmas = EventService.calculateEvent(25)
        assertEquals(expect.christmas, christmas.christmas)
    }
}