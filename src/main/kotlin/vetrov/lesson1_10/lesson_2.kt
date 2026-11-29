package vetrov.lesson1_10

fun main() {

    val a = 5
    val b = 7
    val sum = a + b
    println(sum)

    val intNum1: Int = 10
    val intNum2: Int = 3
    println(intNum1 / intNum2)

    val floatNum1: Float = 10.0f
    val floatNum2: Float = 3f
    println(floatNum1 / floatNum2)

    val doubleNum1: Double = 10.0
    val doubleNum2: Double = 3.0
    println(doubleNum1 / doubleNum2)

    val complexExpression = (a + b) * 2 - 4 / 2  //порядок как в математике
    println(complexExpression)

    //остаток от деления %
    println(10 % 3)
    println(10 % 2)

    //конечный тип переменной
    val f = intNum1 + floatNum1
    println(f::class.java.simpleName) // float, получаем имя класса переменной

    val f1 = intNum1 + floatNum1 + doubleNum1
    println(f1) //double

    var counter = 0
    counter = counter + 1
    counter += 1
    counter++ //инкремент

    println(counter)

    counter = counter - 1
    counter -= 1
    counter-- //постфиксный декремент
    --counter //префиксный декремент

    //операторы сравнения
    //a = 5, b = 7
    println(a > b)
    println(a < b)
    println(a >= b)
    println(a <= b)
    println(a == b)
    println(a != b)

}