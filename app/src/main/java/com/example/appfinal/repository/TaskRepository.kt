package com.example.appfinal.repository

import com.example.appfinal.data.TaskDao
import com.example.appfinal.data.TaskEntity

class TaskRepository(
    private val dao: TaskDao
) {

    fun getAllTasks() = dao.getAllTasks()

    suspend fun insertTask(task: TaskEntity) {
        dao.insertTask(task)
    }

    suspend fun deleteTask(task: TaskEntity) {
        dao.deleteTask(task)
    }

    suspend fun deleteAllTasks() {
        dao.deleteAllTasks()
    }
}