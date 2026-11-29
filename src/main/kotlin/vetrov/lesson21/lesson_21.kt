package vetrov.lesson21

import java.io.File

//Extensions

fun main() {

    val file = File("textFile.txt")
    file.writeToFileAndSend()
    file.writeText("dfghjkl")

    println(file.nameWitoutExtensions)
}

fun File.writeToFileAndSend() {

    val message = "some message to file"
    createNewFile()
    writeText(message)
    println("message: \"$message\" added to file $name and send")
}

//свойства-расширения:

val File.nameWitoutExtensions: String
    get() = name.substringBeforeLast(".")