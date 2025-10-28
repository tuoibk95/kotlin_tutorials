package com.example.firstkotlin.lab

import com.example.firstkotlin.StudentModel

class labday3 {
}

/**
 * Funtional & Lambda nâng cao
 *
 * - Hiểu sâu lambda, higher-order function.
 * - Thành thạo scope functions (let, run, apply, also, with).
 * - Biết cách dùng các hàm functional (map, filter, reduce, fold, flatMap, groupBy, …).
 * - Hiểu immutability (tính bất biến) và pure function (hàm thuần).
 * - Viết code Kotlin hiện đại, ngắn gọn và “đẹp như sách giáo khoa”.
 */

/**
 * Tên hàm	        Trả về	                            this / it	          Dùng khi nào
 * let	            Giá trị cuối lambda	                it	                  Xử lý hoặc kiểm tra null
 * run	            Giá trị cuối lambda	                this	              Chạy khối code & trả về kết quả
 * apply	        Object gốc	                        this	              Dùng để khởi tạo object
 * also	            Object gốc	                        it	                  Dùng khi muốn “log” hoặc thực hiện hành động phụ
 * with	            Giá trị cuối lambda	                this	              Dùng với object có sẵn
 */

val name1: String? = "Tuoi"
val message = "Kotlin".run {
    val length = length
    "Chuỗi này dài $length kí tự."
}
val user3 = User("Tươi", 25).apply {
    println("Tạo user: $name, tuổi $age")
}

val list3 = mutableListOf(1,3,5)

fun main() {
    println(name1)
    name?.let { println("Tên $name1") } // chỉ chạy nếu không null
    println(message)
    println(user3)
    with(user3) {
        println("Tên $name, tuổi $age")
        println("Use with2")
    }
    list3.also {
        println(it)
    }.apply {
        add(4)
    }.also {
        println(it)
    }

    testScopeFunctions(1)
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