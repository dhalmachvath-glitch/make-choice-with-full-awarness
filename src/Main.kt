
fun main() {
    val number = 15
    // If-else
    if (number % 2 == 0)

        println("$number is even")
    else
        println("$number is odd")
    // When expression (like switch)
    when (number) {
        in 1..10 -> println("Between 1 and 10")
        in 11..20 -> println("Between 11 and 20")
        else -> println("Above 20")
    }
    // For loop
    for (i in 1..5) {
        println("Count: $i")
    }
}
