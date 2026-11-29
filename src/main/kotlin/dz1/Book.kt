package dz1

//Comparable не знала вообще

class Book(
    val title: String,
    val price: Int,
    val author: String
) : Comparable<Book> {

    override fun compareTo(other: Book): Int {
        val title = this.title.compareTo(other.title)
        if (title != 0) return title  //если равно 0, то названия одинаковые
        val author = this.author.compareTo(other.author)
        if (author != 0) return author
        return other.price.compareTo(this.price)
    }
}