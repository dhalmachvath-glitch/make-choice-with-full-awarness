

data class Person(val name: String, var age: Int)


fun main() {

    val person = Person("Emma", 25)

    println(person)

    person.age = 26

    println("${person.name} is now ${person.age} years old.")

}
