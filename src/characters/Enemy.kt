package characters

open class Enemy(
    name: String,
    hp: Int = 0,
    element: String = "Неизвестный",
    val aggressionLevel: Int = 2
) : GameCharacter(name, hp, element) {
    fun takeDamage(amount: Int) {
        println("$name получает $amount урона!")
        println()
        hp -= amount
        if (hp < 0) hp = 0
        println("Осталось HP врага: $hp")
    }
    fun isStrong(): Boolean {
        return hp > 100
    }
    fun getThreatLevel(): String {
        if (hp < 0) {
            return "Некорректное здоровье"
        }
        return when {
            hp <= 50 -> "Низкий"
            hp >= 150 -> "Средний"
            else -> "Высокий"
        }
    }
    fun calculatePower(): Int {
        return hp * aggressionLevel
    }
}