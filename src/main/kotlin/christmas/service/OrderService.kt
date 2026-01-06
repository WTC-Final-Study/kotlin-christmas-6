package christmas.service

import christmas.constant.Category
import christmas.constant.message.ErrorMessage
import christmas.model.Menu

object OrderService {

    val menuList: MutableList<Menu> = mutableListOf()

    init {
        initMenus()
    }

    private fun initMenus() {
        loadAppetizer()
        loadMain()
        loadDesert()
        loadDrink()
    }

    private fun loadAppetizer() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.APPETIZER ,"양송이수프", 6000))
        menus.add(Menu(Category.APPETIZER, "타파스", 5500))
        menus.add(Menu(Category.APPETIZER, "시저샐러드", 8000))
        menuList.addAll(menus)
    }

    private fun loadMain() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.MAIN, "티본스테이크", 55000))
        menus.add(Menu(Category.MAIN, "바비큐립", 54000))
        menus.add(Menu(Category.MAIN, "해산물파스타", 35000))
        menus.add(Menu(Category.MAIN, "크리스마스파스타", 25000))
        menuList.addAll(menus)
    }

    private fun loadDesert() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.DESERT, "초코케이크", 15000))
        menus.add(Menu(Category.DESERT, "아이스크림", 5000))
        menuList.addAll(menus)
    }

    private fun loadDrink() {
        val menus = mutableListOf<Menu>()
        menus.add(Menu(Category.DRINK,"제로콜라", 3000))
        menus.add(Menu(Category.DRINK, "레드와인", 60000))
        menus.add(Menu(Category.DRINK, "샴페인", 25000))
        menuList.addAll(menus)
    }

    fun checkOrder(order: String) {
        val orderMenus = order.split(",")
        val orderCategories = mutableListOf<Category>()
        //존재하는 메뉴인지
        orderMenus.forEach {
            val name = it.split("-").first()
            require(menuList.firstOrNull { it.name == name } != null) { ErrorMessage.INVALID_ORDER.toString() }
            orderCategories.add(menuList.first { it.name == name }.category)
        }
        //음료만 시킨거 아닌지
        if(orderCategories.contains(Category.DRINK)) {
            require(orderCategories.size > 1) { ErrorMessage.INVALID_ORDER.toString() }
        }
    }
}