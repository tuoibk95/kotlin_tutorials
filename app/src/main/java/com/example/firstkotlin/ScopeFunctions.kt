package com.example.firstkotlin

class ScopeFunctions {
}

fun main() {
    testScopeFunctions(5)
}

fun testScopeFunctions(param : Int) {
    when(param) {
        1 -> useLet()
        2 -> useRun()
        3 -> useWith()
        4 -> useApply()
        5 -> useAlso()
        else -> println("Không có hàm tương ứng")
    }
}
// Xử lý giá trị nullable
// ?.let {} thay vì if (x != null) {}
fun useLet() {
    val soA : Int = 5
    soA.let {
        println(it)
    }

    val chuoi : String = "Le Van Tuoi"
    chuoi.let {
        if(it.length > 0) {
            println(it.length)
        }
        else {
            println(0)
        }
    }
}

// trả về kết quả của lambda (chạy logic trên object)
fun useRun() {
    val chuoi : String? = "Le Van Tuoi"
    chuoi?.run {
        if(this.isEmpty()) {
            println(0)
        }
        else {
            println(this.length)
        }
    }
}

// Gộp nhiều tháo tác trên object
fun useWith() {
    var soBcopy : Int = 10
    with(soBcopy) {
        soBcopy += 2
        println(soBcopy)
    }
}

// trả về object ban đầu (Khởi tạo object, thiết lập giá trị)
fun useApply() {
    val std : StudentModel = StudentModel("B1191", "LVT1", 7.5f)
    std.apply {
        isGraduated = true
        age = 23
    }
    println(std.getStudentInfo())
}

// trả về object ban đầu (gán giá trị)
fun useAlso() {
    val numbers = mutableListOf(1, 2, 3, 4).also {
        println("Before modification: $it")
    }.map { it * 2 } // Giữ nguyên danh sách gốc nhưng tạo danh sách mới

    println("After modification: $numbers")
}