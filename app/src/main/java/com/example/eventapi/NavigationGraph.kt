package com.example.eventapi

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun NavigationGraph(nav: NavHostController) {
    NavHost(navController = nav, startDestination = "list") {

        composable("list") { EventListScreen(nav) }

        composable("create") { CreateEventScreen(nav) }

        composable("update/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")!!.toInt()
            UpdateEventScreen(nav, id)
        }
    }
}
