package christmas.view

import camp.nextstep.edu.missionutils.Console
import christmas.constant.OutputMessage

object InputView {

    fun inputDay(): String {
        println(OutputMessage.GREET.toString())
        println(OutputMessage.INPUT_DAY.toString())
        return Console.readLine()
    }

    fun inputMenu(): String {
        println(OutputMessage.INPUT_MENU.toString())
        return Console.readLine()
    }
}