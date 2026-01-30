package com.example.viikotehtava1.viewmodel

import androidx.lifecycle.ViewModel
import com.example.viikotehtava1.model.Task
import com.example.viikotehtava1.model.mockTasks
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate

class TaskViewModel : ViewModel() {

    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks

    init {
        _tasks.value = mockTasks
    }

    fun addTask(title: String) {
        val current = _tasks.value
        val newTask = Task(
            id = (current.maxOfOrNull { it.id } ?: 0) + 1,
            title = title,
            description = "New task",
            priority = 1,
            dueDate = LocalDate.now().plusDays(7),
            done = false
        )
        _tasks.value = current + newTask
    }

    fun toggleDone(id: Int) {
        _tasks.update { list ->
            list.map { task ->
                if (task.id == id) task.copy(done = !task.done) else task
            }
        }
    }

    fun removeTask(id: Int) {
        _tasks.update { list ->
            list.filter { it.id != id }
        }
    }

    fun updateTask(updated: Task) {
        _tasks.update { list ->
            list.map { task ->
                if (task.id == updated.id) updated else task
            }
        }
    }
}
