package pets

class Bear(name: String) : Pet(name = name, speed = 50, maxHealth = 550) {
    val strength = Int
    override fun makeSound() {
        println("$name рычит.")
    }

    override fun describe() {
        println("У Балу силушка богатырская - 350")
    }
}