package com.example.viikko1.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.viikko1.model.Task
import com.example.viikko1.viewmodel.TaskViewModel
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun HomeScreen(
    viewModel: TaskViewModel = viewModel()
) {
    val tasks by viewModel.tasks.collectAsState()
    val selectedTask by viewModel.selectedTask.collectAsState()

    var newTaskTitle by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Task list", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(16.dp))

        Row {
            TextField(
                value = newTaskTitle,
                onValueChange = { newTaskTitle = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Add task") }
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (newTaskTitle.isNotBlank()) {
                    viewModel.addTask(
                        Task(
                            id = System.currentTimeMillis().toInt(),
                            title = newTaskTitle,
                            description = "",
                            priority = 1,
                            dueDate = "2026-01-30",
                            done = false
                        )
                    )
                    newTaskTitle = ""
                }
            },
                colors = ButtonDefaults.buttonColors(
                containerColor = Color.Green,
                contentColor = Color.White
                )
            ) {
                Text("Add")
            }
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { viewModel.sortByDueDate() }) {
                Text("Sort by date")
            }
            Button(onClick = { viewModel.filterByDone(true) }) {
                Text("Done")
            }
            Button(onClick = { viewModel.clearFilter() }) {
                Text("All")
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn {
            items(tasks) { task ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { viewModel.selectTask(task) }
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    checked = task.done,
                                    onCheckedChange = {
                                        viewModel.toggleDone(task.id)
                                    }
                                )
                                Text(
                                    task.title,
                                    modifier = Modifier.padding(start = 8.dp),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                            Text(
                                task.description,
                                modifier = Modifier.padding(start = 40.dp),
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                "Due: ${task.dueDate}",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 40.dp)
                            )
                        }

                    }
                }
            }
        }
        if (selectedTask != null) {
            DetailDialog(
                task = selectedTask!!,
                onClose = { viewModel.closeDialog() },
                onUpdate = { updated ->
                    viewModel.updateTask(updated)
                    viewModel.closeDialog()
                },
                onDelete = {
                    viewModel.removeTask(selectedTask!!.id)
                    viewModel.closeDialog()
                }
            )
        }
    }
}


