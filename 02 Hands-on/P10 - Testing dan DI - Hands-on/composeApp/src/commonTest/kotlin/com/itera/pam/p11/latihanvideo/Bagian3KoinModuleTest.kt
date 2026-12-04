package com.itera.pam.p11.latihanvideo

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertSame

val dataModule = module {
    single<SumberTugas> { SumberTugasPalsu() }
}

val uiModule = module {
    viewModelOf(::KoinLatihanViewModel)
}

class KoinLatihanViewModel(private val sumberTugas: SumberTugas) : ViewModel() {
    fun status(): String = "Siap membuat laporan"
}

@Composable
fun LayarUtamaKoin() {
    KoinApplication(application = { modules(dataModule, uiModule) }) {
        val viewModel: KoinLatihanViewModel = koinViewModel()
        Text(viewModel.status())
    }
}

private val sumberUji = SumberTugasPalsu()

val modulUji = module {
    single<SumberTugas> { sumberUji }
}

class ModulAplikasiTest : KoinTest {
    private val sumber: SumberTugas by inject()

    @BeforeTest
    fun mulaiKoin() {
        startKoin { modules(modulUji) }
    }

    @AfterTest
    fun tutupKoin() {
        stopKoin()
    }

    @Test
    fun injeksiMemakaiInstanceDariModulUji() {
        assertSame(sumberUji, sumber)
    }
}
