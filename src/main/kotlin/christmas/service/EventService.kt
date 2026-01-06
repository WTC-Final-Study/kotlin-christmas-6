package christmas.service

import christmas.model.Event

object EventService {

    fun calculateEvent(day: Int): Event {
        val christmasEvent = calcChristmasEvent(day)
        return Event(christmasEvent,0,0,0,0)
    }

    private fun calcChristmasEvent(day: Int): Int {
        if(day > 25) return 0
        val default = 1000
        val discount = 100 * (day-1)
        return default + discount
    }
}