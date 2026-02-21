package com.example.viikko1.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viikko1.data.model.Task
import com.example.viikko1.viewmodel.TaskViewModel
import androidx.compose.material3.TopAppBar


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: TaskViewModel,
    onNavigateCalendar: () -> Unit,
    onNavigateSettings: () -> Unit
) {
    val tasks by viewModel.filteredTasks.collectAsState()
    val showDoneOnly by viewModel.showDoneOnly.collectAsState()
    val selectedTask by viewModel.selectedTask.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Task list") },
                actions = {
                    IconButton(onClick = onNavigateCalendar) {
                        Icon(Icons.Default.CalendarMonth, "Calendar")
                    }
                    IconButton(onClick = onNavigateSettings) {
                        Icon(Icons.Default.Settings, "Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                FilterButton(
                    text = "All",
                    selected = !showDoneOnly,
                    onClick = { viewModel.setShowDoneOnly(false) }
                )
                FilterButton(
                    text = "Done",
                    selected = showDoneOnly,
                    onClick = { viewModel.setShowDoneOnly(true) }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn {
                items(tasks) { task ->
                    TaskCard(
                        task = task,
                        onToggle = { viewModel.toggleTask(task) },
                        onClick = { viewModel.openTask(task) },
                        onDelete = { viewModel.removeTask(task) }
                    )
                }
            }
        }

        if (showAddDialog) {
            AddDialog(
                onClose = { showAddDialog = false },
                onUpdate = {
                    viewModel.addTask(it)
                    showAddDialog = false
                }
            )
        }

        if (selectedTask != null) {
            DetailDialog(
                task = selectedTask!!,
                onClose = { viewModel.closeDialog() },
                onUpdate = {
                    viewModel.updateTask(it)
                    viewModel.closeDialog()
                },
                onDelete = {
                    viewModel.removeTask(it)
                    viewModel.closeDialog()
                }
            )
        }
    }
}

@Composable
fun TaskCard(
    task: Task,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.done,
                onCheckedChange = { onToggle() }
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium
                )

                if (task.description.isNotBlank()) {
                    Text(
                        text = task.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = task.dueDate,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}

@Composable
fun FilterButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val colors = if (selected) {
        ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )
    } else {
        ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }

    Button(
        onClick = onClick,
        colors = colors,
        modifier = Modifier.fillMaxWidth(0.5f)
    ) {
        Text(text)
    }
}

