import kotlin.system.exitProcess

fun main() {
    // Budget
    var budget = 20000

    // Groceries
    val groceries: List<Grocery> = listOf(
        Grocery.Meat("Chicken Drumstick", 2000, 24),
        Grocery.Meat("Beef Tenderloin", 3000, 40),
        Grocery.Meat("Pork", 2500, 34),
        Grocery.Vegetable("Cabbage", 1000, 23),
        Grocery.Vegetable("Broccoli", 1500, 34),
        Grocery.Vegetable("Tomato", 1000, 23),
        Grocery.Vegetable("Leek", 500, 24),
        Grocery.Fruit("Apple", 300, 23),
        Grocery.Fruit("Orange", 400, 22),
        Grocery.Fruit("Blueberry", 500, 20)
    )

    // Bought groceries
    val groceriesBought : MutableList<Grocery> = mutableListOf()

    // Loop
    while(budget > 0){
        // List out the grocery items
        println("Here are the available grocery items!")
        groceries.forEachIndexed { index, grocery ->
            when (grocery) {
                is Grocery.Meat -> {
                    println("${index + 1}. ${grocery.name} - ${grocery.price}$ - Protein:${grocery.protein}g")
                }

                is Grocery.Vegetable -> {
                    println("${index + 1}. ${grocery.name} - ${grocery.price}$ - Fibre:${grocery.fibre}g")
                }

                is Grocery.Fruit -> {
                    println("${index + 1}. ${grocery.name} - ${grocery.price}$ - Vitamin-C:${grocery.vitaminC}mg")
                }
            }
        }

        // Print out remaining dollars
        println("You have $budget dollars remaining!")

        // Accept and read the input
        println("Please choose the grocery to buy:")
        val input = readlnOrNull()
        val groceryNumber = input?.toIntOrNull()

        // Add condition to whether buy the grocery or not.
        if(groceryNumber == null || groceryNumber == 0){
            println("The grocery number must be a number")
            continue
        } else if(groceryNumber > groceries.count()){
            println("Please choose one of the available items.")
            continue
        } else {
            val currentGrocery = groceries[groceryNumber - 1]
            if(budget < currentGrocery.price){
                println("You don't have enough money!")
            } else {
                budget -= currentGrocery.price
                groceriesBought.add(currentGrocery)
            }
        }
    }

    // Result
    println("\nGroceries bought!!!")
    for(bought in groceriesBought){
        println(bought.name)
    }
}

sealed class Grocery(
    val name: String,
    val price: Int,
) {
    class Meat(name: String, price: Int, val protein: Int) : Grocery(name, price)

    class Vegetable(name: String, price: Int, val fibre: Int) : Grocery(name, price)

    class Fruit(name : String, price : Int, val vitaminC : Int) : Grocery(name, price)
}



