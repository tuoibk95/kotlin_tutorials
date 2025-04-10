package com.example.firstkotlin

var isGraduated : Boolean? = false
class StudentModel(val studentCode : String, var studentName : String, var averageScore : Float) {
    var isGraduated : Boolean? = false
    var age : Int? = null

    constructor(studentCode : String, studentName : String, averageScore : Float, isGraduated : Boolean, age : Int) : this(studentCode, studentName, averageScore) {
        this.isGraduated = isGraduated
        this.age = age
    }

    fun getStudentInfo() : String {
        var info : String
        if (isGraduated != null && age != null) {
            info = "Student Code: $studentCode, Student Name: $studentName, Average Score: $averageScore, Graduated: $isGraduated, Age: $age"
        } else {
            info = "Student Code: $studentCode, Student Name: $studentName, Average Score: $averageScore"
        }
        return info
    }
}