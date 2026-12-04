package com.itera.pam.p8.latihanvideo

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts.RequestPermission
import androidx.activity.result.contract.ActivityResultContracts.TakePicturePreview
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

@Composable
fun TombolFoto() {
    val context = LocalContext.current
    var foto by remember { mutableStateOf<Bitmap?>(null) }
    val kamera = rememberLauncherForActivityResult(TakePicturePreview()) { hasil ->
        foto = hasil
    }
    val izinKamera = rememberLauncherForActivityResult(RequestPermission()) { diizinkan ->
        if (diizinkan) {
            kamera.launch()
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(
            onClick = {
                val sudahDiizinkan = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED
                if (sudahDiizinkan) {
                    kamera.launch()
                } else {
                    izinKamera.launch(Manifest.permission.CAMERA)
                }
            }
        ) {
            Text("Ambil Foto Bukti")
        }
        foto?.let {
            Image(bitmap = it.asImageBitmap(), contentDescription = "Foto bukti")
        }
    }
}
