package vetrov.lesson22

//data class
// equals() - сравнение двух объектов
// hashCode() - уникальный код объекта
// toString() - строковое представление
// copy() - копирование объекта

fun main() {

    val word = Word("Red", "Красный")
    println(word)
}

data class Word(
    val text: String,
    val translate: String


) {
    override fun toString(): String {
        return "Word(text = '$text', translate = '$translate')"
    }
}