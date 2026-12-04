package com.itera.pam.p11.latihanvideo

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val dataModule = module {
    single<SumberTugas> { SumberTugasPalsu() }
}

val uiModule = module {
    viewModelOf(::FormLaporanViewModel)
}

@Composable
fun LayarUtamaKoin() {
    KoinApplication(application = { modules(dataModule, uiModule) }) {
        val viewModel: FormLaporanViewModel = koinViewModel()
        Text(if (viewModel.hasilKirim == null) "Siap membuat laporan" else "Laporan diproses")
    }
}
