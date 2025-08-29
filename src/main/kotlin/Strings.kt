fun main(){
    // String creation
    val normalString = "This is CMP.\nWill this replace Flutter?"
    val rawString = """
        I hear by announce the grand opening of CMP course. 
        Any who want to learn it shall register. 
    """.trimIndent()

    println(normalString)
    println(rawString)

    // String operations
    val movieName = "Wolverine"
    println(movieName.length) // movieName.count() also works
    println(movieName.uppercase()) // Note that it produces a new string. Does not mutate the original
    println(movieName.lowercase()) // Note that it produces a new string. Does not mutate the original

    val movieDescription = "Wolverine, one of the X-men tears through bad guys with his claws."
    println(movieDescription.contains("one"))
    println(movieDescription.startsWith("Wolverine"))
    println(movieDescription.endsWith("claws."))

    val teacher = "Zaw Htet Naing"
    val newTeacher = teacher.replace("Naing", "Aung") // Produces a new string
    println(newTeacher)
    println(teacher) // Original string remains the same

    val stringWithWhiteSpaces = "     Kotlin and CMP     "
    val trimmedString = stringWithWhiteSpaces.trim()
    println(trimmedString)

    val languagesString = "Kotlin, Java, C++, C, Go"
    val languages : List<String> = languagesString.split(",")
    println(languages)

    // String Interpolation
    val age = 30
    println("His age is $age")

    val firstNumber = 10
    val secondNumber = 20
    println("The sum is ${firstNumber + secondNumber}")
}