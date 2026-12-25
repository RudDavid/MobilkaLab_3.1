package com.example.tasks.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tasks.data.TasksRepository
import com.example.tasks.ui.detail.TaskDetailScreen
import com.example.tasks.ui.editor.TaskEditorScreen
import com.example.tasks.ui.home.TasksHomeScreen
import com.example.tasks.ui.home.TasksViewModel

@Composable
fun TasksNavGraph(repository: TasksRepository) {
    val navController = rememberNavController()
    val homeViewModel: TasksViewModel = viewModel(
        factory = TasksViewModel.factory(repository)
    )

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            TasksHomeScreen(
                viewModel = homeViewModel,
                onAddClick = { date ->
                    navController.navigate("editor?dateEpochDay=${date.toEpochDay()}")
                },
                onTaskClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        composable(
            route = "editor?dateEpochDay={dateEpochDay}&taskId={taskId}",
            arguments = listOf(
                navArgument("dateEpochDay") { type = NavType.LongType; defaultValue = 0L },
                navArgument("taskId") { type = NavType.IntType; defaultValue = -1 }
            )
        ) { entry ->
            val epoch = entry.arguments?.getLong("dateEpochDay") ?: 0L
            val taskId = entry.arguments?.getInt("taskId") ?: -1
            TaskEditorScreen(
                repository = repository,
                initialDateEpochDay = epoch,
                editingTaskId = taskId.takeIf { it > 0 },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "detail/{taskId}",
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { entry ->
            val taskId = entry.arguments?.getInt("taskId") ?: return@composable
            TaskDetailScreen(
                taskId = taskId,
                repository = repository,
                onEditClick = { id ->
                    navController.navigate("editor?taskId=$id")
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}

