package dz3

fun main() {

    val testLinkedList = MyLinkedList()
    testLinkedList.add(12)
    testLinkedList.add(1)
    testLinkedList.add(4)
    testLinkedList.add(6)
    testLinkedList.add(6)

    testLinkedList.remove(1)

    testLinkedList.contains(6)

    testLinkedList.printList()
}