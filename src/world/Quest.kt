package world


class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String,
    val questType: QuestType
) : Mission(title, reward) {
    fun printInfo() {
        println("Название квеста: $title | Тип квеста: ${questType.description} | Время выполнения: $duration | Награда: $reward золотых | Уровень сложности: $difficulty")
    }
    //    fun init(title: String, duration: Int, reward: Int, difficulty: String) {
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//    }
//    constructor (title: String, duration: Int, reward: Int, difficulty: String) {
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//}
    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}")
    }
    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }
    fun goldPerHour(): Int {
        require(duration >= 0) {
            "Длительность и награда не могут быть отрицательной!"
        }
        return if (duration == 0) 0 else reward / duration
    }
}