package dz2

fun main() {

    val testPerson1 = Person("Anna", 18)
    val testPerson11 = Person("Anna", 18)
    val testPerson111 = Person("Anna", 18)

    val hashMapPersons = hashMapOf<Person, String>(testPerson1 to "1", testPerson11 to "11", testPerson111 to "111")
    val newTestPerson = Person("Anna", 18)
    val testMap = hashMapPersons[newTestPerson]

    hashMapPersons.forEach(::println)




}