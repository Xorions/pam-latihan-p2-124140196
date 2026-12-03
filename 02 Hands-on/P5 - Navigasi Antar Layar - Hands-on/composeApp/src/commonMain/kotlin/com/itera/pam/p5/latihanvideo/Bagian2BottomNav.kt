package com.itera.pam.p5.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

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
