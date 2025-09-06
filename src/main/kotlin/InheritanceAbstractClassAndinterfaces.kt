// Normal Inheritance. Open class
open class Software(
    val name: String
) {
    fun release() {
        println("Deploying $name")
    }

    override fun toString(): String {
        return "Software(name='$name')"
    }
}

class MobileApp(name: String, val buildNumber : Int) : Software(name)

// Abstract class
abstract class ComputerPart(val name: String){
    fun assemble(){
        println("Assembling $name")
    }
}

class CPU(name: String) : ComputerPart(name)
class GPU(name : String) : ComputerPart(name)

// Interface
interface MovieApiService{
    fun getAllMovies() : List<String>
    fun getSingleMovie(movieId : Int) : String
}

class MovieApiServiceImpl : MovieApiService{
    override fun getAllMovies(): List<String> {
        return listOf("John Wick", "Deadpool")
    }

    override fun getSingleMovie(movieId: Int): String {
        return "Jurassic World"
    }
}

// Sealed Class
sealed class AppRoutes{
    class Login() : AppRoutes()
    class Register() : AppRoutes()
    class Home() : AppRoutes()
}

// Sealed Interface. Supports multiple inheritance
sealed interface Shape{
    class Circle() : Shape
    class Rectangle() : Shape

    // PrintableTriangle is both a Shape and Printable
    class PrintableTriangle() : Shape, Printable{
        override fun print() {
            println("Printing the triangle")
        }
    }
}

interface Printable{
    fun print()
}

fun main() {
    // Normal inheritance
    val chatGpt = Software(name = "Chatgpt")
    println(chatGpt)
    val facebook = MobileApp(name = "Facebook", buildNumber = 1)
    println(facebook)
    facebook.release()

    // Abstract class
    val ryzen55600 = CPU("Ryzen 5 5600")
    ryzen55600.assemble()

    val rtx4090 = GPU(name = "Rtx 4090")
    rtx4090.assemble()

    // Interface
    val movieApiService : MovieApiService = MovieApiServiceImpl() // Explain abstraction and polymorphism here.
    println(movieApiService.getAllMovies())
    println(movieApiService.getSingleMovie(1))

    // Sealed class
    val route : AppRoutes = AppRoutes.Login()
    // Sealed Class + when -> No need to use else branch in when.
    // More precise and less error prone
    when(route){
        is AppRoutes.Login ->{
            // Smart cast
            println("Going to login")
        }
        is AppRoutes.Register -> {
            println("Going to register")
        }

        is AppRoutes.Home -> {
            println("Going to home")
        }
    }

    // Sealed interface
    val shape : Shape = Shape.PrintableTriangle()
    when(shape){
        is Shape.Circle -> {
            // do nothing
        }
        is Shape.Rectangle -> {
            // do nothing
        }
        is Shape.PrintableTriangle -> {
            // Smart cast
            shape.print()
        }
    }
}