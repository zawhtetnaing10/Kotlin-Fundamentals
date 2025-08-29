// Classes are final by default
class SoftwareEngineer(val name: String, var age: Int) {

    // Static - Class level
    companion object {
        val CORE_SKILL = "Problem Solving"
    }

//    val name: String // Variables are public by default, we need private keyword for for the private feature
//    val age: Int
//
//    // Secondary constructor
//    constructor(name: String, age: Int) {
//        this.name = name
//        this.age = age
//    }

    fun code() {
        println("$name is coding")
    }

    // toString()
    override fun toString(): String {
        return "SoftwareEngineer(name='$name', age=$age)"
    }

    // hashcode and equals
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as SoftwareEngineer

        if (name != other.name) return false
        if (age != other.age) return false

        return true
    }

    override fun hashCode(): Int {
        var result = name.hashCode()
        result = 31 * result + age
        return result
    }
}

// Already has hashCode, equals, toString() and copy() functions
// Mostly used in Mobile app as data containers which will hold the data returned
// from network and persistence.
// Designed as a simple immutable data containers. Not for inheritance.
data class Company(
    val name: String,
    val employees: Int,
) {
    fun updateApp() {
        println("We're updating our facebook app.")
    }
}

// object means the class is singleton.
// We don't have to implement the singleton pattern manually
object Repository {
    fun provideData(): String {
        return "Movie List : John Wick, Avengers"
    }
}

fun main() {
    // Normal class
    val johnSE = SoftwareEngineer("John", 30)
    // Getters and Setters. Automatic encapsulation
    println(johnSE.name) // name is accessed via getter
    johnSE.age = 25
    println(johnSE.age)

    johnSE.code()
    println(SoftwareEngineer.CORE_SKILL)

    // Data class
    val meta = Company("Meta", 1000)
    println(meta)
    // Destructuring declaration. Rarely used.
    val (companyName, noOfEmployees) = meta
    println("$companyName, $noOfEmployees")
    // Copy function. Will mostly be used when updating states in immutable function
    val copiedCompany = meta.copy(employees = 100)
    println(copiedCompany)
    meta.updateApp()

    // object
    Repository.provideData()
}