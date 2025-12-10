package christmas.domain.model.event

enum class Badge(val label: String, val threshold: Int) {
    SANTA("산타", 20_000),
    TREE("트리", 10_000),
    STAR("별", 5_000),
    NONE("없음", 0);

    companion object {
        fun getBadge(total: Int): Badge {
            return when {
                total >= SANTA.threshold -> SANTA
                total >= TREE.threshold -> TREE
                total >= STAR.threshold -> STAR
                else -> NONE
            }
        }
    }
}
