package com.itera.pam.p8.latihanvideo

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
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
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

@Composable
fun TombolFoto() {
    val context = LocalContext.current
    var foto by remember { mutableStateOf<Bitmap?>(null) }
    var pernahMemintaIzin by remember { mutableStateOf(false) }
    var ditolakPermanen by remember { mutableStateOf(false) }
    val kamera = rememberLauncherForActivityResult(TakePicturePreview()) { hasil ->
        foto = hasil
    }
    val izinKamera = rememberLauncherForActivityResult(RequestPermission()) { diizinkan ->
        if (diizinkan) {
            ditolakPermanen = false
            kamera.launch()
        } else {
            val activity = context as? Activity
            ditolakPermanen = pernahMemintaIzin && activity != null &&
                !ActivityCompat.shouldShowRequestPermissionRationale(
                    activity,
                    Manifest.permission.CAMERA
                )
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
                    ditolakPermanen = false
                    kamera.launch()
                } else {
                    pernahMemintaIzin = true
                    izinKamera.launch(Manifest.permission.CAMERA)
                }
            }
        ) {
            Text("Ambil Foto Bukti")
        }
        if (ditolakPermanen) {
            Button(
                onClick = {
                    val uri = Uri.fromParts("package", context.packageName, null)
                    context.startActivity(
                        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, uri)
                    )
                }
            ) {
                Text("Buka Pengaturan")
            }
        }
        foto?.let {
            Image(bitmap = it.asImageBitmap(), contentDescription = "Foto bukti")
        }
    }
}
