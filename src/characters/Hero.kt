package characters
import world.Quest
import magic.Spell

class Hero(
    name: String,
    val gender: String = "Неизвестно",
    val role: String = "Неизвестно",
    val level: Int = 0,
    element: String = "Неизвестно",
    hp: Int = 0,
    var mp: Int = 0,
    val experience: Int = 0
) : GameCharacter(name, hp, element) {
    fun sayHello() {
        println("Я - $name, мой путь только начинается!")
    }

    fun showStats() {
        println("Имя: $name | Класс: $role | HP: $hp | MP: $mp | Level: $level | Element: $element")
    }

    fun meditate() {
        println("$name медитирует...")
        mp += 20
        println("Мана восстановлена! Текущая мана: $mp")
    }

    fun takeDamage(amount: Int) {
        println("$name получает $amount урона!")
        hp -= amount
        println("Осталось здоровья: $hp")
    }

    fun castSpell(): Boolean {
        if (mp >= 10) {
            mp -= 10
            println("$name использует магию!")
            return true
        } else {
            println("Недостаточно маны! У вас только $mp.")
            return false
        }
    }

    fun heal() {
        if (mp >= 10) {
            mp -= 10
            hp += 10
            println("Лечусь! Восстановлено здоровье, потрачено 10 маны.\n Здоровье: $hp | Мана: $mp")
        } else {
            println("Недостаточно маны! У вас только $mp")
        }
    }

    fun greet(name: String) {
        println("Привет, $name!")
    }

    fun attack(enemy: Enemy, damage: Int) {
        println("$name атакует врага ${enemy.name}!")
        enemy.takeDamage(damage)
    }

    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int) {
        println("$name использует заклинание '$spellName' против ${enemy.name}!")
        if (element == enemy.element) {
            println("Стихии совпадают! Урон снижен.")
            val reducedDamage = damage / 2
            enemy.takeDamage(amount = reducedDamage)
        } else {
            enemy.takeDamage(amount = damage)
        }
        mp -= 10
        if (mp < 0) mp = 0
        println("Осталось маны: $mp")
    }

    fun duel(opponent: Hero) {
        println("Дуэль между $name и ${opponent.name} начинается!")
        println("$name атакует первым!")
        opponent.takeDamage(amount = 15)
        println("${opponent.name} отвечает!")
        this.takeDamage(amount = 15)
        println("Дуэль завершена.")
        println("Состояние героев:")
        this.showStats()
        opponent.showStats()
    }

    fun isAlive(): Boolean {
        return hp > 0
    }

    fun canAcceptQuest(quest: Quest): Boolean {
        val canAccept = when (quest.difficulty.lowercase()) {
            "легкий" -> level >= 1
            "средний" -> level >= 3
            "сложный" -> level >= 5
            else -> false
        }
        if (canAccept) {
            println("$name может принять квест <<${quest.title}>>")
        } else {
            println("$name не может принять квест <<${quest.title}>>. Требуется более высокий уровень")
        }
        return canAccept
    }

    fun canCast(spell: Spell): Boolean {
        val nameLength = spell.name.length <= level * 2
        val size = spell.width <= 5 && spell.height <= 5
        return nameLength && size
    }
}