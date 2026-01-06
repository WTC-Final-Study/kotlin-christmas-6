package christmas.service

import christmas.constant.Category
import christmas.constant.message.ErrorMessage
import christmas.model.Menu

object OrderService {

    private val menuBoard: MutableList<Menu> = mutableListOf()
    private val orders: MutableMap<Menu, Int> = mutableMapOf()

    init {
        initMenus()
    }

    fun getOrders() = orders

    private fun initMenus() {
        loadAppetizer()
        loadMain()
        loadDesert()
        loadDrink()
    }

    private fun loadAppetizer() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.APPETIZER, "양송이수프", 6000))
        menus.add(Menu(Category.APPETIZER, "타파스", 5500))
        menus.add(Menu(Category.APPETIZER, "시저샐러드", 8000))
        menuBoard.addAll(menus)
    }

    private fun loadMain() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.MAIN, "티본스테이크", 55000))
        menus.add(Menu(Category.MAIN, "바비큐립", 54000))
        menus.add(Menu(Category.MAIN, "해산물파스타", 35000))
        menus.add(Menu(Category.MAIN, "크리스마스파스타", 25000))
        menuBoard.addAll(menus)
    }

    private fun loadDesert() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.DESERT, "초코케이크", 15000))
        menus.add(Menu(Category.DESERT, "아이스크림", 5000))
        menuBoard.addAll(menus)
    }

    private fun loadDrink() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.DRINK, "제로콜라", 3000))
        menus.add(Menu(Category.DRINK, "레드와인", 60000))
        menus.add(Menu(Category.DRINK, "샴페인", 25000))
        menuBoard.addAll(menus)
    }

    fun checkOrder(order: String) {
        val orderMenus = order.split(",")
        val orderCategories = mutableSetOf<Category>()
        //존재하는 메뉴인지
        orderMenus.forEach {
            val name = it.split("-").first()
            require(menuBoard.any { it.name == name }) { name }
            orderCategories.add(menuBoard.first { it.name == name }.category)
        }
        //음료만 시킨거 아닌지
        if (orderCategories.contains(Category.DRINK)) {
            require(orderCategories.size > 1) { ErrorMessage.INVALID_ORDER.toString() }
        }
        saveOrder(orderMenus)
    }

    private fun saveOrder(inputOrders: List<String>) {
        inputOrders.forEach {
            val name = it.split("-").first()
            val amount = it.split("-").last()
            val category = menuBoard.first { it.name == name }.category
            val price = menuBoard.first { it.name == name }.price
            val order = Menu(category, name, price)
            orders[order] = amount.toInt()
        }
    }
}