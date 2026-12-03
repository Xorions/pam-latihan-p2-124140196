package com.itera.pam.p5.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun Bagian1NavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Daftar) {
        composable<Daftar> { LayarTujuan(navController, "Daftar") }
        composable<Form> { LayarTujuan(navController, "Form") }
        composable<Detail> { entry ->
            val detail = entry.toRoute<Detail>()
            LayarTujuan(navController, "Detail ${detail.id}")
        }
        composable<Profil> { LayarTujuan(navController, "Profil") }
        composable<Pengaturan> { LayarTujuan(navController, "Pengaturan") }
        composable<ContohRute> { LayarTujuan(navController, "Contoh Serializable") }
    }
}

@Composable
private fun LayarTujuan(navController: NavHostController, judul: String) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(judul)
        Button(onClick = { navController.navigate(Daftar) }) {
            Text("Daftar")
        }
        Button(onClick = { navController.navigate(Form) }) {
            Text("Form")
        }
        Button(onClick = { navController.navigate(Detail(1)) }) {
            Text("Detail")
        }
        Button(onClick = { navController.navigate(Profil) }) {
            Text("Profil")
        }
        Button(onClick = { navController.navigate(Pengaturan) }) {
            Text("Pengaturan")
        }
        Button(onClick = { navController.navigate(ContohRute) }) {
            Text("Contoh Serializable")
        }
        Button(onClick = { navController.popBackStack() }) {
            Text("Kembali")
        }
    }
}
