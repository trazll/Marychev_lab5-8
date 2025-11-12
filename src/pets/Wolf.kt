package pets

class Wolf(name: String) : Pet(name = name, speed = 100, maxHealth = 250) {
    val packsize = Int
    override fun makeSound() {
        println("$name воет.")
    }

    override fun describe() {
        println("У Фенрир размер стаи - 5")
    }
}