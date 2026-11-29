package vetrov.lesson1_10

fun main() {

    //диапазоны (интервалы)
    val range1 = 42..442
    val range2 = 42 until 442
    val range3 = 'a' until 'z'
    val range4 = 42.1..442.1
    val range5 = 42.1f..442.1f
    val range6 = 42..442 step 2
    val range7 = 42 downTo 442 step 2

    //проверяем принадлежность какого-то значения к интервалу
    val a = 52 in range1
    val b = 52 !in range1
    println(a)
    println(b)

    //если известно, какое количество итераций цикла нужно совершить,то следует использовать for
    //если неизвестно, какое количество итераций цикла нужно совершить, или условие меняется по ходу сценария программы,то следует использовать while

//    for (i in 5 downTo 1) {
//        println("Реклама закончится через $i")
//        Thread.sleep(1000)
//    }

    for (i in range2 step 8) {
        println(i)
    }

    //операторы перехода: break, continue, return

    for (i in 5 downTo 1) {
        if (i == 3) {
//            println("Пользователь нажал на кнопку stop")
//            break

//            println("i == 3 не будет распечатана")
//            continue //прерывается всего лишь текущий круг, а не весь цикл

            return //программа завершит свое выполнение
        }
        println("Реклама закончится через $i")
        Thread.sleep(1000)
    }

    println("Продолжение работы")

}