
fun main() {
    val numbers = listOf(1, 2, 3, 4, 5)

    val doubled = numbers.map { it * 2 }
    val evens = numbers.filter { it % 2 == 0 }
    val sum = numbers.reduce { acc, n -> acc + n }

    println("Doubled: $doubled")
    println("Evens: $evens")
    println("Sum: $sum")
}
