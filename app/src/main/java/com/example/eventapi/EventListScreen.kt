package com.example.eventapi

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.eventapi.api.ApiClient
import com.example.eventapi.model.Event
import kotlinx.coroutines.launch

@Composable
fun EventListScreen(nav: NavHostController) {

    val scope = rememberCoroutineScope()
    var events by remember { mutableStateOf<List<Event>>(emptyList()) }

    LaunchedEffect(true) {
        scope.launch {
            val res = ApiClient.api.getEvents()
            events = res.data ?: emptyList()
        }
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {

        Button(onClick = { nav.navigate("create") }) {
            Text("Create Event")
        }

        Spacer(Modifier.height(16.dp))

        events.forEach { event ->
            Card(
                Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
                    .clickable { nav.navigate("update/${event.id}") }
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text(event.title, style = MaterialTheme.typography.titleLarge)
                    Text(event.date)
                    Text(event.location)
                }
            }
        }
    }
}
