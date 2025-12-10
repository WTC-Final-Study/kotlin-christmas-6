package christmas.domain.model.event

enum class Badge(val label: String, val baseAmount: Int) {
    SANTA("산타", 20_000),
    TREE("트리", 10_000),
    STAR("별", 5_000),
    NONE("없음", 0);

    companion object {
        fun getBadge(total: Int): Badge {
            return when {
                total >= SANTA.baseAmount -> SANTA
                total >= TREE.baseAmount -> TREE
                total >= STAR.baseAmount -> STAR
                else -> NONE
            }
        }
    }
}
