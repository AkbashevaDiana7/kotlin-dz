package vetrov.lesson15

interface Movable {

    fun startEngine() {
        println("Двигатель запущен")
    }

    fun prepareForTakeOf()

    fun prepareForLanding()
}