package christmas.service

import christmas.constant.Category
import christmas.model.Menu

object OrderService {

    val menuList: MutableMap<Category, List<Menu>> = mutableMapOf()

    fun initMenus() {
        loadAppetizer()
        loadMain()
        loadDesert()
        loadDrink()
    }

    private fun loadAppetizer() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu("양송이수프", 6000))
        menus.add(Menu("타파스", 5500))
        menus.add(Menu("시저샐러드", 8000))
        menuList[Category.APPETIZER] = menus
    }

    private fun loadMain() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu("티본스테이크", 55000))
        menus.add(Menu("바비큐립", 54000))
        menus.add(Menu("해산물파스타", 35000))
        menus.add(Menu("크리스마스파스타", 25000))
        menuList[Category.MAIN] = menus
    }

    private fun loadDesert() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu("초코케이크", 15000))
        menus.add(Menu("아이스크림", 5000))
        menuList[Category.DESERT] = menus
    }

    private fun loadDrink() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu("제로콜라", 3000))
        menus.add(Menu("레드와인", 60000))
        menus.add(Menu("샴페인", 25000))
        menuList[Category.DRINK] = menus
    }
}