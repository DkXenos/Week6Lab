package com.jason.week6lab.soal2.route

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PersonPin
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.intl.Locale
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jason.week6lab.soal2.view.FriendView
import com.jason.week6lab.soal2.view.ProfileView
import com.jason.week6lab.soal2.view.WorkoutView
import com.jason.week6lab.soal2.view.AddWorkOutForm
import com.jason.week6lab.soal2.viewmodel.Soal2Viewmodel

@Composable
fun AppRoute(
    modifier: Modifier = Modifier,
    viewModel: Soal2Viewmodel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentView = AppView.entries.find { it.name == currentDestination?.route } ?: AppView.PROFILE

    val isAddingWorkout by viewModel.isAddingWorkout.collectAsState()
    val formState by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            MyTopAppBar(currentView = currentView)
        },
        bottomBar = {
            MyBottomNavigationBar(
                navController = navController,
                currentDestination = currentDestination
            )
        }
    ) { innerPadding ->
        NavHost(
            modifier = modifier.padding(innerPadding),
            navController = navController,
            startDestination = AppView.PROFILE.name
        ) {
            composable(route = AppView.PROFILE.name) {
                ProfileView(viewModel)
            }
            composable(route = AppView.WORKOUTS.name) {
                WorkoutView(viewModel)
            }
            composable(route = AppView.FRIENDS.name) {
                FriendView(viewModel)
            }
        }
        AddWorkOutForm(
            isActive = isAddingWorkout,
            state = formState,
            onDismiss = viewModel::hideAddWorkoutForm,
            onSave = viewModel::saveWorkout,
            onTitleChange = viewModel::onTitleChange,
            onTypeChange = viewModel::onTypeChange,
            onCaloriesChange = viewModel::onCaloriesChange,
            onIconSelected = viewModel::onIconSelected
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(
    currentView: AppView,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(
                text = currentView.title,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold
            )
        },
        modifier = modifier
    )
}

@Composable
fun MyBottomNavigationBar(
    navController: NavHostController,
    currentDestination: NavDestination?
) {
    NavigationBar {
        AppView.entries.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.name.lowercase().capitalize(Locale.current)) },
                selected = currentDestination?.hierarchy?.any { it.route == item.name } == true,
                onClick = {
                    navController.navigate(item.name) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}

enum class AppView(val title: String, val icon: ImageVector) {
    PROFILE("Profile", Icons.Filled.PersonPin),
    WORKOUTS("Workouts", Icons.Filled.LocalFireDepartment),
    FRIENDS("Friends", Icons.Filled.People),
}