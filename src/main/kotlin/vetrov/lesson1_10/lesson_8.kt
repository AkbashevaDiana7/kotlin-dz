package vetrov.lesson1_10

fun main() {

    val arrayOfIngredients = arrayOf("яйцо", "помидор", "зелень", "соль", "перец")
    val intArray1: IntArray = intArrayOf(3, 2, 1)
    val charArray1: CharArray = charArrayOf('1', '2', '3')

//    val intArray2 = arrayOf()
    var intArray3 = intArrayOf(1, 2, 3, 4, 5)
    intArray3 = intArrayOf(1, 2, 3, 4, 5)
    println(intArray3.size)
    println(arrayOfIngredients.indexOf("помидор"))

    arrayOfIngredients[4] = "паприка"

    arrayOfIngredients.set(1,"капуста")
    println(arrayOfIngredients.get(1))

    for (i in arrayOfIngredients) {
        println(i)
    }


}