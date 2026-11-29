package dz2

data class Person(
    val name: String,
    val age: Int,
) {

    override fun equals(other: Any?): Boolean {
        if (other !is Person) return false
        return other.name == name && other.age == age
    }

    override fun hashCode(): Int {
        return name.hashCode()
    }


}