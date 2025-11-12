fun greet(name: String?): String {
    return "Hello, ${name ?: "Guest"}!"
}

fun main() {
    println(greet("Alex"))
    println(greet(null))
}
