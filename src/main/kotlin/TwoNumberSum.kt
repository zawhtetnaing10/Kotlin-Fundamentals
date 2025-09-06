fun twoNumberSum(numbers : List<Int>, target : Int) : List<Int>{
    val map = hashMapOf<Int, Boolean>()

    for(num in numbers){
        val subtraction = target - num

        if(map.containsKey(subtraction)){
            return listOf(num, subtraction)
        } else {
            map[num] = true
        }
    }

    return listOf()
}

fun main(){
    println(twoNumberSum(listOf(2,3,7,9,8), 5))
    println(twoNumberSum(listOf(3,3,4,7,8), 11))
}



data class Movie(
    val name : String,
    val rating : Double
)
