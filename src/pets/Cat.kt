package pets

class Cat(name: String) : Pet(name = name, speed = 80, maxHealth = 150) {
    val stealthLevel = Int
    override fun makeSound() {
        println("$name мяукает.")
    }

    override fun describe() {
        println("Наш мурзик скрытый (90 скрытность!) и тихий!")
    }
}