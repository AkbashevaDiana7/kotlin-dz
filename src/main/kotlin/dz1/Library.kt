package dz1

class Library {

    private val _books: MutableList<Book> = mutableListOf()

    val books: List<Book>
        get() = _books.toList()

    val sortedBooks: List<Book>
        get() = _books.sorted()

    fun chooseBook(maxPrice: Int, title: String, authorName: String): Book {
        for (book in _books) {
            if (book.price <= maxPrice && book.title == title && book.author == authorName) return book
        }
        throw BookNotFoundException()
    }

    private fun getRandomBook(): Book {
        return Book(bookTitles.random(), (1..200).random(), bookAuthors.random())
    }

    init {
        for (i in 1..1000) {
            _books.add(getRandomBook())
        }
    }
}