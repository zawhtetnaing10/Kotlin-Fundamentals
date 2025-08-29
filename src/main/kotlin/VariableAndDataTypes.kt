const val FRAMEWORK = "CMP"

fun main() {
    // Variable declaration
    val firstByte : Byte = 127
    val firstShort : Short = 3267
    val firstInt : Int = 121212131
    val firstLong : Long = 23232323L

    val firstBoolean : Boolean = false

    val firstChar : Char = 'a'

    val firstString : String = "Hello"

    println(firstByte)
    println(firstShort)
    println(firstInt)
    println(firstLong)
    println(firstBoolean)
    println(firstChar)
    println(firstString)

    // Type inference
    val secondString = "Hello world"
    val secondInt = 32
    println(secondString::class.java)
    println(secondInt::class.java)

    // var and val
    var thirdInt = 32
    thirdInt = 64

    val thirdString = "This is new"
    //thirdString = "" // Shows an error

    // Optional
    var fourthInt : Int? // No need to assign a value
    var fifthInt : Int = 333 // Must assign a value or else it'll show an compilation error

    // Preferences.
    // Use val by default, only when the variable needs to be updated, use var
    // Use non-optional by default. Only when the variable can be null, use optional

    println(FRAMEWORK)
}