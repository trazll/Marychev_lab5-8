package pets

class Eagle(name: String) : Pet(name = name, speed = 250, maxHealth = 50) {
    val flightHeight = Int
    override fun makeSound() {
        println("$name кричит.")
    }

    override fun describe() {
        println("Скайвинд своим острым взглядом видит всё далеко")
    }
}