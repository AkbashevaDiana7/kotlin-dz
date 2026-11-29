package vetrov.lesson1_10

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    var nameOfOrders: Int = 42
    val welcomeMessage: String = "Welcome to our app!"
//    println(nameOfOrders)
    println(welcomeMessage)

    nameOfOrders = 52
    println(nameOfOrders)

    //const val - константа

    //целочисленные
    val intNum1: Int = -2147483648 // 32 bit
    val intNum2: Int = 2147483647 // 32 bit
    val longNum: Long = 10L // 64 bit
    val shortNum: Short = 32000 // 16 bit
    val byteNum: Byte = 127 // 8 bit
    val unsignedNum: UInt = 2147483647u // 32 bit

    //вещественные (числа с плавающей точкой). по умолчанию double

    val doubleNum: Double = 234.45 // 64 bit
    val floatNum: Float = 876.3f // 32 bit

    //символьная и строковая группы

    val stringValue: String = "this is string fghjk"
    val charValue: Char = '1' //обязательно в одинарных кавычках

    //логические

    val trueValue: Boolean = true
    val falseValue: Boolean = false

}