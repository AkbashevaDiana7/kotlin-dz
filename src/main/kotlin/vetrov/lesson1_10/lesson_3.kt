package vetrov.lesson1_10

fun main() {

    val greeting = "Hello"
    val space = ' '
    val userName = "Star Lord"

    //конкатенация строк
    println(greeting + ", " + userName + "!" + space + "What is your main question?")

    //строковые шаблоны или же интерполяция строк
    println("$greeting, $userName! What is your main question?")
    println("To which you can respond ${40 + 2}")

    val multiString = """
        hjkl
            jkl
       dfgh
      
    """.trimMargin()
    println(multiString)

    //экранирование символов
    val phrase = "And she said - \"it is magnificent!\" "
    println(phrase)
}