import java.util.Collections

fun main() {
    // List
    val numbers = listOf(1,2,3,4,5,6,7,8,9,10)
    println(numbers)

    // Set
    val numbersSet = setOf(1,2,3,3,4,5,6)
    println(numbersSet)

    // Map
    val scores = hashMapOf<String, Int>(
        "Chelsea" to 3,
        "Man United" to 3,
        "Arsenal" to 6
    )
    println(scores)

    // Collection operations
    // Map
    val doubledList = numbers.map { it * 2 }
    println(doubledList)

    // Filter
    val evenNumbers = numbers.filter { it % 2 == 0 }
    println(evenNumbers)

    // Take
    val firstTwoNumbers = numbers.take(2)
    println(firstTwoNumbers)

    // Take last
    val lastTwoNumbers = numbers.takeLast(2)
    println(lastTwoNumbers)

    // Drop
    val firstTwoNumbersDropped = numbers.drop(2)
    println(firstTwoNumbersDropped)

    // Drop Last
    val lastTwoNumbersDropped = numbers.dropLast(2)
    println(lastTwoNumbersDropped)

    // Distinct
    val duplicateNumbers = listOf(1,1,1,1,2,2,2,3,3,3,3,3,3)
    val distinctNumbers = duplicateNumbers.distinct()
    println(distinctNumbers)

    // First and FirstOrNull
    val firstNumber = numbers.first()
    println(firstNumber)

    val emptyList = listOf<String>()
    println(emptyList.firstOrNull())

    // Count
    println(numbers.count())

    // Sum
    println(numbers.sum())

    // Reduce
    val result = numbers.reduce{ first, second ->
        first + second
    }
    println(result)

    // Zip
    val firstList = listOf(1,2,3,4,5)
    val secondList = listOf(6,7,8,9,10)
    val pairedList = firstList.zip(secondList)
    println(pairedList)

    // Group By
    val programmers = listOf(
        Programmer("John", "C"),
        Programmer("Mary", "C"),
        Programmer("James", "Dart"),
        Programmer("Melina", "Dart"),
        Programmer("Kane", "Kotlin")
    )
    val programmersWithLanguages = programmers.groupBy { it.programmingLanguage }
    println(programmersWithLanguages)
}

data class Programmer (
    val name : String = "",
    val programmingLanguage : String = ""
)