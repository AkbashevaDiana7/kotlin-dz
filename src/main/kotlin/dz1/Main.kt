package dz1

//Подумай над тем, какие функции должны иметь какие модификаторы доступа
//Посмотри, что теперь у тебя не падает приложение и выводится “Конец программы”

fun main() {

    val library = Library()

    try {
        val testBook = library.sortedBooks[0]
        println(library.chooseBook(testBook.price,testBook.title,testBook.author).title)
        val testBook1 = library.books[0]
        println(library.chooseBook(testBook1.price, testBook1.title, testBook1.author).title)
        val testBook2 = library.books[0]
        println(library.chooseBook(testBook2.price - 1, testBook2.title, testBook2.author).title)

    } catch (exception: BookNotFoundException) {
//        println(exception.message)
        System.err.println(exception.message)
    }
    println("Конец программы")
}