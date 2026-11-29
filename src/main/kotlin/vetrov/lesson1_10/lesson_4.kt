package vetrov.lesson1_10

fun main() {

    //логические операторы
    //&&(и) ||(или) !(не)

    //операторы сравнения
    // >, <, >=, <=, ==, != еще операторы ссылочного сравнения (проверяют, ссылаются ли 2 переменные на один и тот же объект в памяти) === !==
    //результатом всегда будет true или false

    //оператор присваивания =
    val a = 1 + 1

    val userAge = 42
    val comparisonResult: Boolean = userAge >= AGE_OF_MAJORITY && userAge <= RETIREMENT_AGE
    val result = userAge in AGE_OF_MAJORITY..RETIREMENT_AGE
    println("Result is: $comparisonResult")

}

const val AGE_OF_MAJORITY = 18
const val RETIREMENT_AGE = 65