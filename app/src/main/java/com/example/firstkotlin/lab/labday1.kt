package com.example.firstkotlin.lab

/**
 * Cấu trúc cơ bản
 */
class lab2 {
}

var listName : List<String> = listOf("Bình", "Cường", "An")
val x = 10
var day = 3

fun greet(name: String) : String {
    return "Hello $name"
}

fun add(a: Int, b: Int) : Int{
    return a + b + 1
}


fun main() {
    listName.forEach{ name -> println(name)}
    println(greet("LVT"))
    println(add(1, 5))
    if(x > 5) {
        println("Số lớn hơn 5")
    } else {
        println("Số nhỏ hơn 5")
    }

    when(day) {
        1 -> println("Monday")
        2 -> println("Tuesday")
        3 -> println("Other")
        else -> println("Invalid day")
    }

    for (i in 1..x) {
        println(i)
    }

    while (day > 0) {
        println("Con lai: $day")
        day--
    }
}