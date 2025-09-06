fun main(){
    // Non nullable type by default
    val age : Int = 32
    age.minus(1)

    // Nullable type
    val name : String? = null

    // Safe call
    println(name?.length)

    // Assertion
    //println(name!!.length)

//    if(name != null){
//        println("name is not null")
//    } else {
//        println("name is null")
//    }

    // Safe assignment
    val newName = name ?: "Mike"
    println(newName)

    // Safe cast
    val count : Int? = 32 as? Int
    println(count)

    // Checking for null
    count?.let {
        println("count is not null")
    } ?: run {
        println("count is null")
    }

    lateinit var game : String
    game = "Sekiro"
    println(game)
}