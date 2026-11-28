package com.anotherconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.anotherconnect.ui.theme.AnotherConnectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AnotherConnectTheme { Surface(Modifier.fillMaxSize()) { App() } } }
    }
}

@Composable
fun App() {
    val nav = rememberNavController()
    val items = listOf(
        Nav("dashboard","Dashboard",Icons.Filled.Dashboard),
        Nav("devices","Devices",Icons.Filled.Devices),
        Nav("files","Files",Icons.Filled.Folder),
        Nav("clipboard","Clipboard",Icons.Filled.ContentPaste),
        Nav("media","Media",Icons.Filled.PermMedia),
        Nav("camera","Camera",Icons.Filled.PhotoCamera),
        Nav("mic","Mic",Icons.Filled.Mic),
        Nav("audio","Audio",Icons.Filled.VolumeUp),
        Nav("system","System",Icons.Filled.MonitorHeart),
        Nav("settings","Settings",Icons.Filled.Settings),
        Nav("updates","Updates",Icons.Filled.SystemUpdate),
    )
    Scaffold(bottomBar = {
        NavigationBar {
            val cur = nav.currentBackStackEntry?.destination?.route
            items.forEach { it ->
                NavigationBarItem(selected = cur == it.r, onClick = { nav.navigate(it.r){launchSingleTop=true;restoreState=true} }, icon={Icon(it.i,it.l)}, label={Text(it.l)})
            }
        }
    }) { p ->
        NavHost(nav, startDestination = "dashboard", Modifier.padding(p)) {
            composable("dashboard") { Screen("Dashboard","AnotherConnect — unified device ecosystem") }
            composable("devices") { Screen("Devices","Manage paired and discovered devices") }
            composable("files") { Screen("Files","File manager (SAF integration)") }
            composable("clipboard") { Screen("Clipboard","Clipboard synchronization") }
            composable("media") { Screen("Universal Media","Cameras, microphones, audio routing") }
            composable("camera") { Screen("Camera","Stream camera to Windows") }
            composable("mic") { Screen("Microphone","Stream microphone to Windows") }
            composable("audio") { Screen("Audio","Bidirectional audio streaming") }
            composable("system") { Screen("System Info","Device information and monitoring") }
            composable("settings") { Screen("Settings","Application configuration") }
            composable("updates") { Screen("Updates","GitHub Releases update system") }
        }
    }
}

data class Nav(val r: String, val l: String, val i: ImageVector)

@Composable
fun Screen(title: String, sub: String) {
    Column(Modifier.padding(16.dp)) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(4.dp))
        Text(sub, style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(16.dp))
        Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp)) { Text("Status: ready") } }
    }
}
