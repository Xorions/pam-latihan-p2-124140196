package com.itera.pam.p5.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.hasRoute

@Composable
fun FormLaporan(
    navController: NavController,
    selesai: Boolean,
    onKirim: () -> Unit
) {
    LaunchedEffect(selesai) {
        if (selesai) {
            navController.popBackStack()
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Form laporan")
        Button(onClick = onKirim) {
            Text("Kirim")
        }
    }
}

@Composable
fun LayarFormLaporan(navController: NavController) {
    var selesai by remember { mutableStateOf(false) }

    FormLaporan(
        navController = navController,
        selesai = selesai,
        onKirim = { selesai = true }
    )
}

fun pindahTab(navController: NavController, rute: Any) {
    navController.navigate(rute) {
        popUpTo(navController.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun Bagian2BottomNav() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                val backStackEntry by navController.currentBackStackEntryAsState()
                val destination = backStackEntry?.destination

                NavigationBarItem(
                    selected = destination?.hasRoute<Daftar>() == true,
                    onClick = { pindahTab(navController, Daftar) },
                    icon = { },
                    label = { Text("Daftar") }
                )
                NavigationBarItem(
                    selected = destination?.hasRoute<Profil>() == true,
                    onClick = { pindahTab(navController, Profil) },
                    icon = { },
                    label = { Text("Profil") }
                )
                NavigationBarItem(
                    selected = destination?.hasRoute<Pengaturan>() == true,
                    onClick = { pindahTab(navController, Pengaturan) },
                    icon = { },
                    label = { Text("Pengaturan") }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Daftar,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable<Daftar> { LayarTab(navController, "Daftar", true) }
            composable<Profil> { LayarTab(navController, "Profil") }
            composable<Pengaturan> { LayarTab(navController, "Pengaturan") }
            composable<Form> { LayarFormLaporan(navController) }
        }
    }
}

@Composable
private fun LayarTab(navController: NavController, judul: String, bisaBuatLaporan: Boolean = false) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Halaman $judul")
        if (bisaBuatLaporan) {
            Button(onClick = { navController.navigate(Form) }) {
                Text("Buat laporan")
            }
        }
    }
}
