package com.example.firstkotlin.lab

/**
 * Collection - Tập hợp dữ liệu
 */
class labday2 {
}

val names = listOf("Binh", "Cuong", "An")
val mutableNames = mutableListOf("Nam", "Ha")

// SET - loại bỏ trùng lặp
val numbers = setOf(1,2,2,3)

// Map
val numbersMap = mapOf("one" to 1, "two" to 2)
val mutableMap = mutableMapOf("A" to 1)

// Thao tác thông thường
val list = listOf(1,2,3,4,6)

// Null-safety
val name: String? = null

// Lambda & higher-order functions
fun operate(x: Int, y: Int, op: (Int, Int) -> Int) : Int = op(x,y)
fun calculate(x: Int, y: Int, operation: (Int, Int) -> Int) : Int {
    return operation(x,y)
}

fun getOperation(type: String) : (Int, Int) -> Int {
    return when(type) {
        "add" -> {a, b -> a + b}
        "subtract" -> {a, b -> a - b}
        else -> {a, b -> a * b}
    }
}

val addFunc = getOperation("add")

// Object & class
class Person(val name: String, val age: Int) {
    fun greeting() = println("Hello, my name is $name and I'm $age years old.")
}
val person = Person("LVT", 23)

open class Animal(val name: String) {
    open fun makeSound() {
        println("The animal makes a sound")
    }
}

class Dog(nameDog: String) : Animal(nameDog) {
    override fun makeSound() {
        println("$name The dog barks")
    }
}

val dog = Dog("Milu")

// interface
interface Drawable {
    fun draw()
}

class Circle : Drawable {
    override fun draw() {
        println("Vẽ hình tròn.")
    }
}

// Data class, Enum, Sealed class
data class User(val name: String, val age: Int)
val user = User("NXMinh", 20)

enum class Direction { NORTH, SOUTH, EAST, WEST }

sealed class Result
data class Success(val data: String) : Result()
data class Error(val message: String) : Result()

fun handleResult(result: Result) {
    when(result) {
        is Success -> println("Success: ${result.data}")
        is Error -> println("Error: ${result.message}")
    }
}


fun main() {
    mutableNames.add("Linh")

    println(names[0])
    mutableNames.forEach { println(it) }

    println(numbers)
    println(numbersMap["one"])
    mutableMap["B"] = 2
    println(mutableMap)
    println(list.map { it * 3 })
    println(list.filter { it % 2 == 0 })
    // reduce là một hàm dùng để tổng hợp (reduce/accumulate) các phần tử của một collection thành một giá trị duy nhất
    // sử dụng một hàm truyền vào có hai tham số: accumulator (biến tích lũy) và phần tử tiếp theo.
    println(list.reduceOrNull { acc, i -> acc + i })
    println(name?.length) // -> null an toàn không crash
    println(name ?: "LVT null")
    println(operate(3,4) { a,b -> a + b})

    println(addFunc(4, 5))
    person.greeting()
    dog.makeSound()

    Circle().draw()
    val circle = Circle();
    circle.draw()

    println(user.copy(age = 31))
    println(Direction.EAST)
    handleResult(Error("Xử lý thất bại."))
}