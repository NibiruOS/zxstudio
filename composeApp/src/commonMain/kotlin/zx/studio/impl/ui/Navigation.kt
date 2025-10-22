package zx.studio.impl.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.savedstate.read

private const val HOME = "home"
private const val SNAPSHOTS = "snapshots"
private const val SNAPSHOT = "snapshot"
private const val PROGRAMS = "programs"
private const val PROGRAM = "program"

private const val NAME_PARAM = "name"

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val nav = Nav(navController)
    NavHost(navController = navController, startDestination = HOME) {
        composable(HOME) {
            HomeView(nav)
        }
        composable(SNAPSHOTS) {
            SnapshotsView(nav)
        }
        composable(
            "$SNAPSHOT/{$NAME_PARAM}",
            arguments = listOf(navArgument(NAME_PARAM) { type = NavType.StringType })
        ) {
            SnapshotView(nav, it.arguments?.read {
                getString(NAME_PARAM)
            }!!)
        }
        composable(PROGRAMS) {
            ProgramsView(nav)
        }
        composable(
            "$PROGRAM/{$NAME_PARAM}",
            arguments = listOf(navArgument(NAME_PARAM) { type = NavType.StringType })
        ) {
            ProgramView(nav, it.arguments?.read {
                getString(NAME_PARAM)
            }!!)
        }
    }
}

class Nav(private val navController: NavHostController) {
    fun snapshots() {
        navController.navigate(SNAPSHOTS)
    }

    fun snapshot(name: String) {
        navController.navigate("$SNAPSHOT/$name")
    }

    fun programs() {
        navController.navigate(PROGRAMS)
    }

    fun program(name: String) {
        navController.navigate("$PROGRAM/$name")
    }

    fun back() {
        navController.popBackStack()
    }
}