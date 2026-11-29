package vetrov.lesson1_10

fun main() {

    val userAge = readln().toInt()
    if (userAge >= AGE_OF_MAJORITY1) {
        println("Show special content")
    } else {
        println("Back to main screen")
    }

    val consoleNumber = when (userAge) {
        10 -> {
            println("Additional action")
            "Your number is 10"
        }
        20 -> "Your number is 20"
        42 -> "Your number is 42"
        else -> "Another number"
    }

    println(consoleNumber)
}
const val AGE_OF_MAJORITY1 = 18
