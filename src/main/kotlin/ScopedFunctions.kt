data class OS(var name: String){
    fun installOS(){
        println("Installing $name")
    }
}

fun main() {
    // Let
    var os: OS? = null
    println(os?.let {
        it.name = "windows"
        return@let "The os is ${it.name}"
    })

    // Run
    os = OS(name = "linux")
    val newOS = os.run {
        this.name = "windows"
        return@run this
    }
    println(os)

    // With
    with(os){
        installOS()
    }

    // Apply
    os.apply {
        name = "MacOS"
    }
    println(os)
}