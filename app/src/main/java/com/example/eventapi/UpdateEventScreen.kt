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
fun UpdateEventScreen(nav: NavHostController, id: Int) {

    val scope = rememberCoroutineScope()

    var event by remember { mutableStateOf<Event?>(null) }

    LaunchedEffect(id) {
        event = ApiClient.api.getEventById(id).data
    }

    if (event == null) {
        Text("Loading...")
        return
    }

    var title by remember { mutableStateOf(event!!.title) }
    var date by remember { mutableStateOf(event!!.date) }
    var time by remember { mutableStateOf(event!!.time) }
    var location by remember { mutableStateOf(event!!.location) }
    var desc by remember { mutableStateOf(event!!.description ?: "") }
    var capacity by remember { mutableStateOf(event!!.capacity?.toString() ?: "") }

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
                ApiClient.api.updateEvent(
                    id,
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
            Text("Update")
        }

        Spacer(Modifier.height(10.dp))

        Button(onClick = {
            scope.launch {
                ApiClient.api.deleteEvent(id)
                nav.popBackStack()
            }
        }, colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error)) {
            Text("Delete")
        }
    }
}
