package characters
import world.Quest
import world.QuestType

fun main() {
//    val naruto: characters.Hero = characters.Hero()
//    naruto.name = "Наруто Узумаки"
//    naruto.gender = "Мужской"
//    naruto.role = "Хокаге"
//    naruto.hp = 200
//    naruto.mp = 150
//    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role}\nЗдоровье: ${naruto.hp}\nМана: ${naruto.mp}")
//    val gojo: characters.Hero = characters.Hero()
//    gojo.name = "Годжо Сатору"
//    gojo.gender = "Мужской"
//    gojo.role = "Маг Проклятий"
//    gojo.hp = 160
//    gojo.mp = 360
//    println("Имя: ${gojo.name} \nПол: ${gojo.gender} \nКласс: ${gojo.role}\nЗдоровье: ${gojo.hp}\nМана: ${gojo.mp}")
//    val hero = characters.Hero()
//    print("Введите имя героя: ")
//    hero.name = readln()
//    print("Введите пол героя: ")
//    hero.gender = readln()
//    print("Введите класс героя: ")
//    hero.hp = readln().toInt()
//    print("Введите ману героя: ")
//    hero.mp = readln().toInt()
//    println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role}\nЗдоровье: ${hero.hp}\nМана: ${hero.mp}")
//    val hero1 = characters.Hero(name = "Артур", hp = 100)
//    println("Герой жив? ${hero1.isAlive()}")
//    val hero2 = characters.Hero(name = "Артур", hp = 0)
//    println("Герой жив? ${hero2.isAlive()}")
//
//    val hero = characters.Hero(name = "Артур", level = 4)
//    val easyQuest = world.Quest("Сбор трав", 2, 100, "Легкий")
//    val hardQuest = world.Quest("Охота на дракона", 10, 1000, "Сложный")
//
//    hero.canAcceptQuest(easyQuest)
//    hero.canAcceptQuest(hardQuest)

//    val enemy1 = Enemy("Гоблин", 30)
//    println(enemy1.getThreatLevel())
//
//    val enemy2 = Enemy("Орк", 100)
//    println(enemy2.getThreatLevel())
//
//    val enemy3 = Enemy("Дракон", 200)
//    println(enemy3.getThreatLevel())
//
//    val zombie = Enemy("Зомби", -100)
//    println(zombie.getThreatLevel())

//    val blacksmith = NPC("Кузнец Ульфрик", hasQuest = true)
//    println(blacksmith.giveQuest())
//    blacksmith.trade()
//
//    val dragon = Boss("Алдуин", 500, "Огонь", 4, true)
//    dragon.startPhase(2)
//    println(dragon.dropLoot())
//    dragon.takeDamage(150)

//    val enemy: GameCharacter = Enemy("Джин")
//    val hero: GameCharacter = Hero("Наруто")
//    val npc: GameCharacter = NPC("Торговец")
//
//    (enemy as Enemy).takeDamage(20)
//    enemy.takeDamage(20)
//    println(enemy.name)

    val trader = Trader("Ральф")

    trader.addQuest(Quest("Собрать травы", 2, 50, "Легкий", QuestType.DELIVERY))
    trader.addQuest(Quest("Убить волков", 3, 100, "Средний", QuestType.ELIMINATION))
    trader.showAvailableQuests()
    val selectedQuest = trader.giveQuest(1)
    selectedQuest.describe()
    trader.start()
}