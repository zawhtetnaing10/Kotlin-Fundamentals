fun Int.changeToFormattedNumber() : String{
    return "The number is: $this"
}

val String.lastChar : Char
    get() = this.last()


data class Framework(val name : String, val releaseDate : String)


fun Framework.printInfo(){
    println("$name was released on $releaseDate")
}

fun main(){
    println(4.changeToFormattedNumber())

    println("hello".lastChar)

    Framework(name = "Flutter", releaseDate = "2019").printInfo()
}