package com.example.viikko1.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.viikko1.data.Repository.Repository
import com.example.viikko1.data.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: Repository) : ViewModel() {

    val tasks = repository.tasks
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    private val _showDoneOnly = MutableStateFlow(false)
    val showDoneOnly = _showDoneOnly.asStateFlow()

    val filteredTasks = combine(tasks, showDoneOnly) { tasks, showDone ->
        if (showDone) {
            tasks.filter { it.done }
        } else {
            tasks
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask: StateFlow<Task?> = _selectedTask

    fun setShowDoneOnly(value: Boolean) {
        _showDoneOnly.value = value
    }

    fun openTask(task: Task) {
        _selectedTask.value = task
    }

    fun closeDialog() {
        _selectedTask.value = null
    }

    fun addTask(task: Task) = viewModelScope.launch {
        repository.insert(task)
    }

    fun updateTask(task: Task) = viewModelScope.launch {
        repository.update(task)
    }

    fun removeTask(task: Task) = viewModelScope.launch {
        repository.delete(task)
    }

    fun toggleTask(task: Task) = viewModelScope.launch {
        repository.update(task.copy(done = !task.done))
    }
}
