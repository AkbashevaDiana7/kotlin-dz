package vetrov.lesson1_10

//функции

fun main() = printNameAndAge(getName(), getAge())


fun getName(): String? {
    println("Введите имя:")
    val name = readLine()
    return name
}

fun getAge(): Int? {
    println("Введите возраст:")
    return readLine()?.toInt()
}

fun printNameAndAge(name: String?, age: Int?) {
    println("Данные пользоввателя: $name, $age лет")
}