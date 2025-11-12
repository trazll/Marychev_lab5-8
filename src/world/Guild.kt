package world

import world.Quest

fun main() {
//    val quest = world.Quest("Охота на гоблинов", 2, 3400, "легкий")
//    val quest = world.Quest("Охота на гоблинов", 2, 3400, "легкий")
//    print("Введите название квеста: ")
//    val title = readln()
//    print("Введите время выполнения (в часах): ")
//    val duration = readln().toInt()
//    print("Введите награду (в монетах)")
//    val reward = readln().toInt()
//    print("Введите уровень сложности: ")
//    val difficulty = readln()
//    quest.title = title
//    quest.duration = duration
//    quest.reward = reward
//    quest.difficulty = difficulty
//    quest.printInfo()
//    quest.init(title, duration, reward, difficulty)
//    quest.init(
//        title = "Охота на тролля",
//        reward = 500,
//        duration = 3,
//        difficulty = "Средний"
//    )
//    val quests = mutableListOf<world.Quest>()
//    for (i in 1..3) {
//        println("Добавим квест #$i")
//        val q = world.Quest()
//        print("Название: ")
//        val title = readln()
//        print("Время (ч): ")
//        val duration = readln().toInt()
//        print("Награда: ")
//        val reward = readln().toInt()
//        print("Сложность: ")
//        val difficulty = readln()
//        q.init(title, duration, reward, difficulty)
//        quests.add(q)
//        println()
//    }
//    println("Все доступные квесты:")
//    for (q in quests) {
//        q.printInfo()
//    }
//    val quest = Quest("Побег из замка", 5, 700, "Сложный")
//    println("Квест сложный? ${quest.isHard()}")
//
//    val quest1 = Quest("Охота", duration = 2, reward = 300, difficulty = "Средний")
//    println(quest1.goldPerHour())
//
//    val quest2 = Quest("Рыбалка", duration = 0, reward = 500, difficulty = "Легкий")
//    println(quest2.goldPerHour())

//    val quest = Quest("Поиск артефакта", 3, 800, "Средний")
//    val contract = Contract("Защита каравана", "Гильдия купцов", "Охрана груза", 1200)
//    val specialOp = SpecialOperation("Операция 'Тень'", 2500, 2, true)
//
//    println("Информация о квесте:")
//    println("Название: ${quest.title}, Награда: ${quest.reward}")
//
//    println("\nИнформация о контракте")
//    println("Название: ${contract.title}, Заказчик: ${contract.clientName}")
//
//    println("\nИнформация о спецоперации:")
//    println("Название: ${specialOp.title}")
//    specialOp.showReward()

//    val missions = listOf<Mission>(
//        Quest("Охота на монстров", 3, 600, "Средний"),
//        SpecialOperation("Ночной рейд", 1500, 2, isCovert = true),
//        Contract("Сопровождение каравана", "Гильдия Торговцев", "Доставить груз через лес", 800, isUrgent = true)
//    )

//    for (mission in missions) {
//        mission.describe()
//        println("Высокая награда? ${if (mission.isHighReward()) "Да" else "Нет"}")
//        println()
//    }
    val escortQuest = Quest(
        title = "Сопроводи торговца до деревени",
        duration = 4,
        reward = 120,
        difficulty = "Средний",
        questType = QuestType.ESCORT
    )
    escortQuest.printInfo()

    val quests = listOf(
        Quest("Сопроводи торговца до деревни", 4, 120, "Средний", QuestType.ESCORT),
        Quest("Убить волков в лесу", 3, 100, "Средний", QuestType.ELIMINATION),
        Quest("Найти древний артефакт", 6, 300, "Высокий", QuestType.EXPLORE),
        Quest("Доставить письмо в замок", 2, 80, "Лёгкий", QuestType.DELIVERY),
        Quest("Победить дракона", 8, 1000, "Легендарный", QuestType.BOSSFIGHT)
    )

    for (quest in quests) {
        quest.describe()
    }

    println("=== Только квесты типа EXPLORE ===")
    showExploreQuests(quests)

}
fun showExploreQuests(quests: List<Quest>) {
    val exploreQuests = quests.filter { it.questType == QuestType.EXPLORE }
}
