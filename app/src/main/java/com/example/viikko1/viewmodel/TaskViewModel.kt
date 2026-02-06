package com.example.viikko1.viewmodel

import androidx.lifecycle.ViewModel
import com.example.viikko1.model.MockTasks
import com.example.viikko1.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val _allTasks = MutableStateFlow<List<Task>>(MockTasks)

    private val _tasks = MutableStateFlow<List<Task>>(MockTasks)
    val tasks: StateFlow<List<Task>> = _tasks

    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask: StateFlow<Task?> = _selectedTask

    private val _addTaskDialogVisible = MutableStateFlow(false)
    val addTaskDialogVisible: StateFlow<Boolean> = _addTaskDialogVisible

    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme


    fun addTask(task: Task) {
        _allTasks.value += task
        _tasks.value = _allTasks.value
    }

    fun toggleDone(id: Int) {
        _allTasks.value = _allTasks.value.map {
            if (it.id == id) it.copy(done = !it.done) else it
        }
        _tasks.value = _allTasks.value
    }

    fun updateTask(updated: Task) {
        _allTasks.value = _allTasks.value.map {
            if (it.id == updated.id) updated else it
        }
        _tasks.value = _allTasks.value
    }

    fun removeTask(id: Int) {
        _allTasks.value = _allTasks.value.filterNot { it.id == id }
        _tasks.value = _allTasks.value
    }

    fun selectTask(task: Task) {
        _selectedTask.value = task
    }

    fun closeDialog() {
        _selectedTask.value = null
    }

    fun filterByDone(done: Boolean) {
        _tasks.value = _allTasks.value.filter { it.done == done }
    }

    fun clearFilter() {
        _tasks.value = _allTasks.value
    }

    fun sortByDueDate() {
        _tasks.value = _tasks.value.sortedBy { it.dueDate }
    }

    fun openTask(id: Int) {
        val task = _tasks.value.find { it.id == id }
        _selectedTask.value = task
    }

    fun openAddDialog() {
        _addTaskDialogVisible.value = true
    }

    fun closeAddDialog() {
        _addTaskDialogVisible.value = false
    }

    fun toggleTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

}
