package vetrov.lesson17

//котлин в местах взаимодействия со свойством под капотом создает геттеры и сеттеры
//когда обращаемся к свойству - геттер
//когда поставляем в него новое значение - сеттер
fun main() {
    val fish = BabelFish(10)
    println("old value: ${fish.nerveSignalLevel}")
    println("old value: ${fish.isTranslated}")
    fish.nerveSignalLevel = 400
    println("new value: ${fish.nerveSignalLevel}")
    println("new value: ${fish.isTranslated}")
}