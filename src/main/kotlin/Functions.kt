// Normal function. First class citizen
fun saySomething(num : Int, function : () -> Unit){
    println("Saying something $num")
    function()
}

fun greet() {
    println("Hello")
}

// Function parameter
fun saySomething(thingToSay: String) {
    println(thingToSay)
}

// Function with return type
fun add(firstNum: Int, secondNum: Int): Int {
    return firstNum + secondNum
}

// Functions assigned to variables and Lambda
val onValueChanged = {
    println("ValueChanged")
}

fun onAction(action: () -> Unit) {
    println("Calling the function passed as argument")
    action()
}

// Functions as return types. Factory function
fun createLogger(type: String): (String) -> Unit {
    return when (type) {
        "console" -> { message ->
            println("Console ====> $message")
        }

        "file" -> { message ->
            println("File =====> $message")
        }

        "network" -> { message ->
            println("Network ====> $message")
        }

        else -> { message ->
            println("Unknown ====> $message")
        }
    }
}

fun main() {
    greet()

    saySomething(thingToSay = "Hello")

    val result = add(2, 3)
    println(result)

    onValueChanged()

    onAction(action = {
        println("Action.")
    })

    // Function as return type
    val logger = createLogger("console")
    logger("This is the message")

    saySomething(3){

    }
}