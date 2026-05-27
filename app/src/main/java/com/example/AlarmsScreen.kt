package com.example

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlarmsScreen(navController: NavController) {
    var currentTime by remember { mutableStateOf("01:18") }
    
    // Simple clock simulation
    LaunchedEffect(Unit) {
        while(true) {
            val h = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
            val m = java.util.Calendar.getInstance().get(java.util.Calendar.MINUTE)
            currentTime = String.format("%02d:%02d", h, m)
            delay(1000)
        }
    }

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
                    IconButton(
                        onClick = { navController.navigate("wakeup") } // Demo wake up screen shortcut
                    ) {
                        Surface(
                            shape = CircleShape, 
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(Icons.Default.Person, "Profile", modifier = Modifier.padding(4.dp))
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            Text("CURRENT TIME", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(8.dp))
            Text(currentTime, style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.onSurface)
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.WbSunny, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Good Morning, Sarah", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text("Upcoming Alarms", style = MaterialTheme.typography.headlineLarge)
                Text("3 Active", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Alarm Item 1
            AlarmCard(
                label = "MORNING RISE",
                time = "06:30",
                amPm = "AM",
                detailIcon = { Icon(Icons.Default.Repeat, null, modifier=Modifier.size(16.dp)) },
                detailText = "Weekdays",
                isActive = true
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Alarm Item 2
            AlarmCard(
                label = "ZEN MEDITATE",
                time = "08:00",
                amPm = "AM",
                detailIcon = { Icon(Icons.Default.Event, null, modifier=Modifier.size(16.dp)) },
                detailText = "Sat, Sun",
                isActive = false
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Alarm Item 3
            AlarmCard(
                label = "EVENING WIND DOWN",
                time = "09:45",
                amPm = "PM",
                detailIcon = { Icon(Icons.Default.Notifications, null, modifier=Modifier.size(16.dp)) },
                detailText = "Daily",
                isActive = true
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Create New Alarm Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(2.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha=0.6f), RoundedCornerShape(16.dp))
                    .clickable { navController.navigate("new_alarm") },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.AddCircle, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("CREATE NEW ALARM", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun AlarmCard(
    label: String,
    time: String,
    amPm: String,
    detailIcon: @Composable () -> Unit,
    detailText: String,
    isActive: Boolean
) {
    var checked by remember { mutableStateOf(isActive) }
    
    val containerColor = if (checked) MaterialTheme.colorScheme.surfaceContainerLow else MaterialTheme.colorScheme.surface
    val opacity = if (checked) 1f else 0.7f
    val elevation = if (checked) 2.dp else 0.dp
    
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = containerColor,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha=0.3f)),
        shadowElevation = elevation,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (checked) {
                Box(modifier = Modifier.width(6.dp).height(100.dp).background(MaterialTheme.colorScheme.primary))
            } else {
                Box(modifier = Modifier.width(6.dp).height(100.dp))
            }
            
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
                    .padding(start = 8.dp)
            ) {
                Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(time, style = MaterialTheme.typography.headlineLarge, color = if(checked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(amPm, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 6.dp))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onSurfaceVariant) {
                        detailIcon()
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(detailText, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.padding(end = 16.dp)
            ) {
                Switch(
                    checked = checked,
                    onCheckedChange = { checked = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                        checkedTrackColor = MaterialTheme.colorScheme.primary,
                        uncheckedThumbColor = MaterialTheme.colorScheme.surfaceVariant,
                        uncheckedTrackColor = MaterialTheme.colorScheme.outlineVariant
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.tertiary)
                }
            }
        }
    }
}
