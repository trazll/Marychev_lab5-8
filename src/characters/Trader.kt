package characters
import world.Quest
import world.QuestType

class Trader(
    val name: String,
    private val quests: MutableList<Quest> = mutableListOf()
) {
    fun showAvailableQuests() {
        println("Доступные квесты от $name:")
        quests.forEachIndexed { index, quest ->
            println("${index + 1}. ${quest.title} (${quest.questType
                .description}) - Награда: ${quest.reward} золота")
        }
    }
    fun giveQuest(index: Int): Quest {
        return quests[index - 1]
    }
    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен в список $name.")
    }
    fun removeQuest(index: Int): Boolean {
        quests.removeAt(index - 1)
        return true
    }

    fun start() {
        println("Торговец $name приветствует вас!")
        while (true) {
            println("\n" + "=".repeat(35))
            println("1 - Добавить квест")
            println("2 - Показать все квесты")
            println("3 - Взять квест (удалить из списка)")
            println("0 - Выйти")
            print("Ваш выбор: ")
            when (readln().trim()) {
                "1" -> addQuestFromInput()
                "2" -> showAvailableQuests()
                "3" -> takeQuestFromInput()
                "0" -> {
                    println("До свидания!")
                    break
                }
            }
        }
    }
    private fun addQuestFromInput() {
        println("Введите название квеста:")
        val title = readln()

        println("Введите длительность (часы):")
        val duration = readln().toInt()

        println("Введите награду (золото):")
        val reward = readln().toInt()

        println("Введите сложность:")
        val difficulty = readln()

        println("Введите тип квеста (DELIVERY, ELIMINATION, ESCORT, EXPLORE, BOSSFIGHT):")
        val questType = QuestType.valueOf(readln().uppercase())

        addQuest(Quest(title, duration, reward, difficulty, questType))
    }
    private fun takeQuestFromInput() {
        showAvailableQuests()
        print("Введите номер квеста: ")
        val index = readln().toInt()
        giveQuest(index)
    }
}