package vetrov.lesson18

import java.util.*

//наследование - это про то, когда экземпляр класса наследника включает в себя и функциональность родителя
//в полиморфизме же больше акцент делается на типах, а не на классах
//важная разница: полиморфизм - это возможность объекта вести себя множеством способов, те с разными реализациями
// наследование - это создание нового класса с использованием свойств и методов родителя
//полиморфизм - это когда один интерфейс используется для разных типов

//3 типа полиморфизма:

// ad hoc когда одна функция выделяется для различных типов данных (по случаю)
// subtyping реализация через принцип постановки Барбары Лисков (полиморфизм включения), реализуется через наследование
// parametric программа может быть реализована через обобщенные типы, т.е без ориентации на конкретный типа - дженерики (параметрический)

//*принцип Барбары Лисков: функции, которые используют базовый тип должны иметь возможность использовать подтипы базового типа, не зная об этом
//т.е объект более узкого типа всегда может использоваться там, где может использоваться объект более широкого типа

fun main() {

    val creationData = Date()

    val messageItem: NotesAppItem = MessageItem("call sister", creationData, "message", "call sister to congratulate")

    val phoneItem: NotesAppItem = PhoneItem("sister's number", creationData, "phone", 89871234567)

    val listItem: NotesAppItem =
        ListItem("todolist", creationData, "message", listOf("wash dog", "do the cleaning", "buy new shoes"))

//    println(messageItem.getItemData())
//    println()
//    println(phoneItem.getItemData())
//    println()
//    println(listItem.getItemData())

    val arrayOfNotes = arrayOf(messageItem, phoneItem, listItem)
    showAllNotes(arrayOfNotes)
}

fun showAllNotes(notes: Array<NotesAppItem>) {
    notes.forEach {
        println(it.getItemData())
    }
}