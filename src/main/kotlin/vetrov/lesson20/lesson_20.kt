package vetrov.lesson20

import java.util.Calendar

// Анонимные функции
//могут быть использованы прямо в момент объявления
//можно сохранять в переменную
//можно сохранять из другого метода
//объявляются с помощью ключевого слова fun

// Лямбда-выражения
// это такой вид объекта, который содержит какой-то блок кода,
// как правило, это небольшая часть кода, содержащая определенную функциональность или выполняющую какое-то действие
// лямбды можно считать за анонимные функции
// объявляются с помощью заключения кода в фигурные скобки

fun main() {

    val calendar: Calendar = Calendar.getInstance()

    val getDaysToEndYear: () -> Int = fun(): Int = 365 - calendar[Calendar.DAY_OF_YEAR]

    println(getDaysToEndYear.invoke()) // invoke - вызывать
    println(getDaysToEndYear())

    val convertEndDaysToMills: (Int) -> Unit = fun(endDays: Int) = println(1000 * 60 * 60 * 24 * endDays)
    convertEndDaysToMills(getDaysToEndYear())

    val printStringWithLambda: (Int) -> String

    printStringWithLambda = {
        "lalala $it"
    }

    printStringWithLambda(42);

    //короткая запись
    { it: Int -> "lalalale $it" }(442)


    //конвертация дней в миллисекунды с лямбдой

    val convertLambda = { endDays: Int ->
        println("Convert from lambda: ${1000 * 60 * 60 * 24 * endDays}")
    }
    convertLambda(getDaysToEndYear())
}