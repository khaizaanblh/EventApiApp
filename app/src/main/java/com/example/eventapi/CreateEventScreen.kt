package com.example.eventapi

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
fun CreateEventScreen(nav: NavHostController) {

    val scope = rememberCoroutineScope()

    var title by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var capacity by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(20.dp)) {

        OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
        OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date") })
        OutlinedTextField(value = time, onValueChange = { time = it }, label = { Text("Time") })
        OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("Location") })
        OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") })
        OutlinedTextField(value = capacity, onValueChange = { capacity = it }, label = { Text("Capacity") })

        Spacer(Modifier.height(20.dp))

        Button(onClick = {
            scope.launch {
                ApiClient.api.createEvent(
                    Event(
                        title = title,
                        date = date,
                        time = time,
                        location = location,
                        description = desc,
                        capacity = capacity.toIntOrNull(),
                        status = "upcoming"
                    )
                )
                nav.popBackStack()
            }
        }) {
            Text("Save")
        }
    }
}
