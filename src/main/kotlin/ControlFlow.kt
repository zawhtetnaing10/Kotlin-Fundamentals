fun main(){
    // if - else
    val score = 85

    if(score >= 80){
        println("Distinction")
    } else if (score >= 60){
        println("Credit")
    } else if (score >= 50) {
        println("Pass")
    } else {
        println("Fail")
    }

    val creditScore = 1000
    if(creditScore > 500) println("Rich") else println("Poor")

    val age = 33
    val ageCategory = if(age < 30) "Young" else "Old"
    println(ageCategory)

    // when
    val day = 3
    when(day){
        1 -> println("Monday")
        2 -> println("Tuesday")
        3 -> println("Wednesday")
        4 -> println("Thursday")
        5 -> println("Friday")
        6 -> println("Saturday")
        7 -> println("Sunday")
        else -> println("Invalid")
    }

    val dayString = when(day){
        1 -> "Monday"
        2 -> "Tuesday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6 -> "Saturday"
        7 -> "Sunday"
        else -> "Invalid"
    }
    println(dayString)

    // Loops
    // For loop
    // Traditional for loop i++
    for(i in 0 .. 4){
        println(i)
    }
    // Traditional for loop i + 2
    for(j in 0..5 step 2){
        println(j)
    }
    // For in
    val languages = listOf("C", "C++", "Java", "Kotlin", "Go")
    for (language in languages){
        println(language)
    }

    // While Loop
    var count = 0
    while(count < 5){
        println(count)
        count++
    }

    // Do-While
    var number = 10
    do{
        println(number)
        number--
    }while(number > 10)
}