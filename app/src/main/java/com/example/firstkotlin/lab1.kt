package com.example.firstkotlin

class lab1 {

    //Numbers
    var byteValue: Byte = 127
    var shortValue: Short = 32767
    var intValue: Int = 2147483647
    var longValue: Long = 9223372036854775807L
    var floatValue: Float = 3.14f
    var doubleValue: Double = 3.141592653589793

    //Characters
    var charValue: Char = 'A'

    //Booleans
    var booleanValue: Boolean = true

    //Strings
    var stringValue: String = "Hello, Kotlin!"

    //Arrays
    var intArray: IntArray = intArrayOf(1, 2, 3, 4, 5)

    //Collections
    var listValue: List<Int> = listOf(1, 2, 3)
    var mutableListValue: MutableList<String> = mutableListOf("a", "b", "c")
    var setValue: Set<Int> = setOf(1, 2, 3)
    var mutableSetValue: MutableSet<String> = mutableSetOf("a", "b", "c")
    var mapValue: Map<Int, String> = mapOf(1 to "one", 2 to "two")
    var mutableMapValue: MutableMap<String, Int> = mutableMapOf("one" to 1, "two" to 2)

    //Nullable
    var nullableString: String? = null
}

fun main() {
    println("Hello World!")
    println("===========")

    val a : Int = 2
    val b = 3
    var c = a + b

    var mess : String = "Tổng 2 số $a và $b là: $c"
    println(mess)

    println(Divisible(4, 2f))

    val arrX = intArrayOf(1,2,3,4)
    val arrY = arrayOf(2.3f, "LVT", 1)

    println(arrY[0])
    println(arrY.size)

    val listFruilt = listOf("Carrot", "Tomato", "Potato")
    for (fruilt in listFruilt) {
        println(fruilt)
    }
    println("###########################################")
    println("Kieu du lieu collection")
    dataTypeCollection()
    println("###########################################")
    println("Kieu du lieu object")
    GetInfoStudent()
}


fun Divisible(numA : Int, numB : Float) : String {
    if(numB == 0f) {
        return "Không thể chia cho 0"
    }

    val thuong = numA / numB
    return thuong.toString()
}

fun dataTypeCollection() {
    val mutableListString : MutableList<String> = mutableListOf("C#", "Java", "Kotlin")
    mutableListString.add("Go")
    mutableListString.removeAt(2)
    println(mutableListString.size)
    mutableListString.forEach{item -> (println(item))}

    val tenSV : String? = "LVT"
    println(useNullSaftyKotlin(tenSV!!))
    // hoặc sử dụng
    if (tenSV != null) {println(useNullSaftyKotlin(tenSV))}
}

fun useNullSaftyKotlin(tenSV : String) : String? {
    when (tenSV) {
        "LVT" -> {
            return "B-1192"
        }
        "LVX" -> {
            return "B-1193"
        }
        else -> return null
    }
    return null
}

fun GetInfoStudent() {
    val std1 : StudentModel = StudentModel("B1191", "LVT1", 7.5f)
    val std2 : StudentModel = StudentModel("B1192", "LVT2", 8.5f)
    val std3 : StudentModel = StudentModel("B1193", "LVT3", 9.5f, true, 23)
    std2.isGraduated = true
    std2.age =  15
    println(std1.getStudentInfo())
    println(std2.getStudentInfo())
    println(std3.getStudentInfo())
    println("--------------------------------------------")
    println("Kieu du lieu list")
    val listStudent : MutableList<StudentModel> = mutableListOf<StudentModel>(std1, std2)
    std3.studentName = "LVT_Edit"
    listStudent.add(std3);
    for (std in listStudent) {
        println(std.getStudentInfo())
    }
    // Duyệt có index
    for (i in listStudent.indices) {
        println(listStudent.get(i).studentName)
    }

    listStudent.forEach{item -> (println(item.studentCode))}
}