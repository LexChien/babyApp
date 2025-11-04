package com.xsoin.babygrowth.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.xsoin.babygrowth.core.ui.theme.GrowthTheme
import com.xsoin.babygrowth.feature.child.ui.ChildEditScreen
import com.xsoin.babygrowth.feature.child.ui.ChildListScreen
import com.xsoin.babygrowth.feature.export.ui.ExportScreen
import com.xsoin.babygrowth.feature.measurement.ui.MeasurementDashboardScreen
import com.xsoin.babygrowth.feature.measurement.ui.MeasurementHistoryScreen
import com.xsoin.babygrowth.feature.settings.ui.SettingsScreen
import com.xsoin.babygrowth.navigation.Destinations

@Composable
fun GrowthAppRoot(modifier: Modifier = Modifier) {
    GrowthTheme {
        val navController = rememberNavController()
        val snackbarHostState = remember { SnackbarHostState() }

        Scaffold(
            modifier = modifier,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Destinations.CHILD_LIST,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Destinations.CHILD_LIST) {
                    ChildListScreen(
                        onAddChild = { navController.navigate(Destinations.CHILD_EDIT) },
                        onChildSelected = { childId ->
                            navController.navigate("${Destinations.MEASUREMENT_DASHBOARD}?childId=$childId")
                        },
                        onEditChild = { childId ->
                            navController.navigate(Destinations.CHILD_EDIT_WITH_ID.replace("{childId}", childId))
                        }
                    )
                }
                composable(Destinations.CHILD_EDIT) {
                    ChildEditScreen(onNavigateUp = { navController.popBackStack() })
                }
                composable(
                    route = Destinations.CHILD_EDIT_WITH_ID,
                    arguments = listOf(navArgument("childId") { type = NavType.StringType })
                ) {
                    ChildEditScreen(onNavigateUp = { navController.popBackStack() })
                }
                composable(
                    route = "${Destinations.MEASUREMENT_DASHBOARD}?childId={childId}",
                    arguments = listOf(navArgument("childId") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    })
                ) { backStackEntry ->
                    val childId = backStackEntry.arguments?.getString("childId")
                    MeasurementDashboardScreen(
                        childId = childId,
                        onShowHistory = { targetChildId ->
                            navController.navigate("${Destinations.MEASUREMENT_HISTORY}?childId=$targetChildId")
                        },
                        onExport = { targetChildId ->
                            navController.navigate("${Destinations.EXPORT}?childId=$targetChildId")
                        }
                    )
                }
                composable(
                    route = "${Destinations.MEASUREMENT_HISTORY}?childId={childId}",
                    arguments = listOf(navArgument("childId") { type = NavType.StringType })
                ) {
                    MeasurementHistoryScreen(onBack = { navController.popBackStack() })
                }
                composable(
                    route = "${Destinations.EXPORT}?childId={childId}",
                    arguments = listOf(navArgument("childId") { type = NavType.StringType })
                ) {
                    ExportScreen(onExportComplete = { navController.popBackStack() })
                }
                composable(Destinations.SETTINGS) {
                    SettingsScreen(onBack = { navController.popBackStack() })
                }
            }
        }
    }
}
