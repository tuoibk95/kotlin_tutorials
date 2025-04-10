package com.example.firstkotlin

val sum = { x: Int, y: Int -> x + y }
val multiply = { x: Int, y: Int -> x * y }
val divide =  {
    soA : Float, soB: Float ->
    {
        if(soB == 0f) {
            println("Không thể chia cho 0")
        }
        else {
            val result = soA / soB
            result
        }
    }
}
val luyThua : (Int) -> Int = { it * it}

class LambdaFucntion {

}

fun main() {
    println(sum(5, 10))
    println(divide(10.toFloat(), 5.toFloat())())
    println(multiply(2,5))
    println(luyThua(5))
}

