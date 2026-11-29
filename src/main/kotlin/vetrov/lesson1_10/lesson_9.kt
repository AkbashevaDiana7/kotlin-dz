package vetrov.lesson1_10

fun main() {

    //List, Set, Map

    //List

    val list1: List<Int> = listOf(1, 2, 3)
    val list2: MutableList<Int> = mutableListOf(1, 2, 3)

    val mutableList1 = mutableListOf<Int>(11, 15, 20, 22, 12, 9, 14, 4, 4)
    mutableList1.add(1)
    mutableList1.add(index = 1, element = 44)
    println(mutableList1.contains(42))
    println(mutableList1.isEmpty())
    println(mutableList1.indexOf(42))
    println(mutableList1.lastIndexOf(4))

    mutableList1.sort() //по возрастанию
    mutableList1.sortDescending() //по убыванию

    mutableList1.reverse() //изменение порядка элементов в списке на обратный

    mutableList1.forEach { println(it) }

    mutableList1.forEach { number ->
        println(number)
    }

    // интервал -> for
    // коллекция -> forEach
    // break / continue -> for

    val mutableList2 = mutableList1.filter {
        it == 42
    }
//    mutableList2.forEach { println(it) }

    val mutableList3 = mutableList1.map {
        it * 2
    }.forEach { println(it) }

}