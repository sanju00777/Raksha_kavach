package com.example.raksha_kavach

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.core.content.ContextCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.raksha_kavach.notification.DailyReminderWorker
import com.example.raksha_kavach.ui.*
import com.example.raksha_kavach.ui.theme.RakshakavachTheme

data class BottomNavItem(val route: String, val label: String, val icon: ImageVector)

class MainActivity : ComponentActivity() {

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { _ ->
            // Schedule regardless — on older APIs permission is auto-granted
            DailyReminderWorker.schedule(this)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        scheduleNotification()
        enableEdgeToEdge()
        setContent {
            RakshakavachTheme {
                val navController = rememberNavController()

                val bottomItems = listOf(
                    BottomNavItem("selector", "Tasks", Icons.Default.CheckCircle),
                    BottomNavItem("incidents", "Incidents", Icons.Default.Warning),
                    BottomNavItem("quiz", "Quiz", Icons.Default.Create),
                    BottomNavItem("score", "Score", Icons.Default.Star),
                    BottomNavItem("tips", "AI Tips", Icons.Outlined.Lightbulb)
                )

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                val showBottomBar = currentRoute in bottomItems.map { it.route }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface
                            ) {
                                bottomItems.forEach { item ->
                                    NavigationBarItem(
                                        selected = currentRoute == item.route,
                                        onClick = {
                                            if (currentRoute != item.route) {
                                                navController.navigate(item.route) {
                                                    popUpTo("selector") { saveState = true }
                                                    launchSingleTop = true
                                                    restoreState = true
                                                }
                                            }
                                        },
                                        icon = { Icon(item.icon, contentDescription = item.label) },
                                        label = { Text(item.label) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = MaterialTheme.colorScheme.primary,
                                            selectedTextColor = MaterialTheme.colorScheme.primary
                                        )
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "selector",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("selector") {
                            TaskSelectorScreen(
                                onTaskSelected = { taskId ->
                                    navController.navigate("checklist/$taskId")
                                }
                            )
                        }
                        composable("checklist/{taskId}") { backStackEntry ->
                            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
                            SafetyGearChecklistScreen(
                                taskId = taskId,
                                onNavigateUp = { navController.navigateUp() },
                                onViewAvatar = { id -> navController.navigate("avatar/$id") }
                            )
                        }
                        composable("avatar/{taskId}") { backStackEntry ->
                            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
                            AvatarScreen(
                                taskId = taskId,
                                onNavigateUp = { navController.navigateUp() }
                            )
                        }
                        composable("incidents") {
                            IncidentLogScreen(
                                onNavigateUp = { navController.navigateUp() }
                            )
                        }
                        composable("quiz") {
                            DailyQuizScreen(
                                onNavigateUp = { navController.navigateUp() }
                            )
                        }
                        composable("score") {
                            SafetyScoreScreen(
                                onNavigateUp = { navController.navigateUp() }
                            )
                        }
                        composable("tips") {
                            SafetyTipScreen(
                                onNavigateUp = { navController.navigateUp() }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun scheduleNotification() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                DailyReminderWorker.schedule(this)
            }
        } else {
            DailyReminderWorker.schedule(this)
        }
    }
}