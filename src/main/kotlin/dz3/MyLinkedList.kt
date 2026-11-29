package dz3

//remove(value: Int) — удаление первого найденного элемента с заданным значением.
//contains(value: Int): Boolean — проверка, есть ли элемент в списке.
//printList() — вывод всех элементов списка в консоль.

class MyLinkedList {
    var head: Node? = null
    var last: Node? = null
    var size = 0

    fun add(value: Int) {
        val node = Node(value)
        if (size == 0) {
            head = node
            last = node
        } else {
            last?.next = node
            last = node
        }
        size++
    }


    fun remove(value: Int) {
        if (size == 0) return
        if (head?.value == value) {
            head = head?.next
            size--
            return
        }
        var current = head
        var before: Node? = null
        while (current != null) {
            if (current.value == value) {
                before?.next = current.next
                size--
                return
            }
            before = current
            current = current.next
        }
    }

    fun contains(value: Int): Boolean {
        if (size == 0) return false
        var current = head
        while (current != null) {
            if (current.value == value) return true
            current = current.next
        }
        return false
    }

    fun printList() {
        var current = head
        while (current != null) {
            println(current.value)
            current = current.next
        }
    }
}