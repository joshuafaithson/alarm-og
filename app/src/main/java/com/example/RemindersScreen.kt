package com.example

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemindersScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text("Sahara Sleep", 
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.primary
                        )
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Person, "Profile")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text("Reminders", style = MaterialTheme.typography.displayMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Your daily routine and upcoming tasks.", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(48.dp))
                
                Text(
                    "Today", 
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha=0.6f))
                Spacer(modifier = Modifier.height(16.dp))
                
                ReminderItem(
                    title = "Evening Wind Down",
                    description = "Start reading and turn off screens.",
                    time = "9:30 PM",
                    isTimeBased = true
                )
                Spacer(modifier = Modifier.height(16.dp))
                ReminderItem(
                    title = "Take Supplements",
                    description = "Magnesium and chamomile extract.",
                    time = "10:00 PM",
                    isTimeBased = true
                )
                
                Spacer(modifier = Modifier.height(48.dp))
                
                Text(
                    "Upcoming", 
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha=0.6f))
                Spacer(modifier = Modifier.height(16.dp))
                
                ReminderItem(
                    title = "Morning Sunlight",
                    description = "15 minutes of direct sunlight exposure.",
                    time = "Tomorrow, 7:30 AM",
                    isTimeBased = false
                )
                Spacer(modifier = Modifier.height(16.dp))
                ReminderItem(
                    title = "Change Bedding",
                    description = "Wash sheets in warm water.",
                    time = "Sunday",
                    isTimeBased = false
                )
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun ReminderItem(title: String, description: String, time: String, isTimeBased: Boolean) {
    var checked by remember { mutableStateOf(false) }
    
    val opacity = if(checked) 0.6f else 1f
    
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha=0.3f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary,
                    uncheckedColor = MaterialTheme.colorScheme.outlineVariant
                )
            )
            Spacer(modifier = Modifier.width(8.dp))
            
            Column(modifier = Modifier.weight(1f).padding(top = 8.dp)) {
                Text(
                    title, 
                    style = MaterialTheme.typography.titleMedium.copy(
                        textDecoration = if(checked) TextDecoration.LineThrough else TextDecoration.None
                    ), 
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha=opacity)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    description, 
                    style = MaterialTheme.typography.bodyMedium, 
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha=opacity)
                )
            }
            
            Row(
                verticalAlignment = Alignment.CenterVertically, 
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Icon(
                    imageVector = if(isTimeBased) Icons.Default.Schedule else Icons.Default.Event,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = if(isTimeBased) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    time, 
                    style = MaterialTheme.typography.bodyMedium, 
                    color = if(isTimeBased) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
