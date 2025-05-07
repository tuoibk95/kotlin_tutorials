package com.example.firstkotlin.App.water

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel

class WellnessViewModel : ViewModel() {
    private val _tasks = getWellnessTasks().toMutableStateList()

    val tasks: List<WellnessTask> get() = _tasks

    private var _count by mutableStateOf(0)
    var count: Int
        get() = _count
        set(value) {
            _count = value
        }

    fun removeWT(item: WellnessTask) {
        _tasks.remove(item)
    }

    fun changeTaskChecked(item: WellnessTask, checked: Boolean) {
        tasks.find { it.id == item.id }?.let { task ->
            task.checked = checked
        }
    }

    fun incrementCount() {
        count++
    }
}

fun getWellnessTasks() = List(30) { i -> WellnessTask(i, "Task # $i") }
