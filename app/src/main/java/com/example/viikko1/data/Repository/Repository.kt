package com.example.viikko1.data.Repository

import com.example.viikko1.data.local.TaskDao
import com.example.viikko1.data.model.Task
import kotlinx.coroutines.flow.Flow

class Repository(private val dao: TaskDao) {

    val tasks: Flow<List<Task>> = dao.getAll()

    suspend fun insert(task: Task) = dao.insert(task)

    suspend fun update(task: Task) = dao.update(task)

    suspend fun delete(task: Task) = dao.delete(task)
}
