package com.itera.pam.p11.latihanvideo

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

interface SumberTugas {
    suspend fun kirim(form: FormLaporanUiState): Result<Unit>
}

class SumberTugasPalsu(var harusGagal: Boolean = false) : SumberTugas {
    val laporanTerkirim = mutableListOf<FormLaporanUiState>()

    override suspend fun kirim(form: FormLaporanUiState): Result<Unit> {
        if (harusGagal) {
            return Result.failure(Exception("Sumber data gagal"))
        }
        laporanTerkirim.add(form)
        return Result.success(Unit)
    }
}

class FormLaporanViewModel(private val sumberTugas: SumberTugas) {
    var hasilKirim: Result<Unit>? = null
        private set

    suspend fun kirim(form: FormLaporanUiState) {
        hasilKirim = sumberTugas.kirim(form)
    }
}

class FormLaporanViewModelTest {
    @Test
    fun berhasilMengirimLaporan() = runTest {
        val sumber = SumberTugasPalsu()
        val viewModel = FormLaporanViewModel(sumber)
        val form = FormLaporanUiState(
            judul = "Laporan kegiatan",
            lokasi = "Gedung A",
            deskripsi = "Kegiatan kelompok"
        )

        viewModel.kirim(form)

        assertTrue(viewModel.hasilKirim?.isSuccess == true)
        assertEquals(listOf(form), sumber.laporanTerkirim)
    }

    @Test
    fun gagalSaatSumberDataError() = runTest {
        val sumber = SumberTugasPalsu(harusGagal = true)
        val viewModel = FormLaporanViewModel(sumber)
        val form = FormLaporanUiState(judul = "Laporan", lokasi = "Gedung A")

        viewModel.kirim(form)

        assertFalse(viewModel.hasilKirim?.isSuccess == true)
        assertEquals("Sumber data gagal", viewModel.hasilKirim?.exceptionOrNull()?.message)
        assertTrue(sumber.laporanTerkirim.isEmpty())
    }
}

data class SaranLaporan(
    val kategori: String,
    val urgensi: String,
    val ringkasanTindakan: String
)

interface AsistenLaporan {
    suspend fun beriSaran(judulTugas: String, deskripsiTugas: String): Result<SaranLaporan>
}

class AsistenPalsu(
    private val saran: SaranLaporan = SaranLaporan(
        kategori = "Tugas kuliah",
        urgensi = "Sedang",
        ringkasanTindakan = "Susun langkah pengerjaan."
    )
) : AsistenLaporan {
    override suspend fun beriSaran(
        judulTugas: String,
        deskripsiTugas: String
    ): Result<SaranLaporan> = Result.success(saran)
}

class AsistenGagal : AsistenLaporan {
    override suspend fun beriSaran(
        judulTugas: String,
        deskripsiTugas: String
    ): Result<SaranLaporan> = Result.failure(Exception("Layanan AI sedang tidak tersedia"))
}

sealed interface AsistenUiState {
    data object Awal : AsistenUiState
    data object Memuat : AsistenUiState
    data class Berhasil(val saran: SaranLaporan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenViewModel(private val asisten: AsistenLaporan) {
    var state: AsistenUiState = AsistenUiState.Awal
        private set

    suspend fun mintaSaran(judulTugas: String, deskripsiTugas: String) {
        state = AsistenUiState.Memuat
        state = asisten.beriSaran(judulTugas, deskripsiTugas).fold(
            onSuccess = { AsistenUiState.Berhasil(it) },
            onFailure = { AsistenUiState.Gagal(it.message ?: "Terjadi kesalahan") }
        )
    }
}

class AsistenViewModelTest {
    @Test
    fun keadaanAwalAdalahAwal() {
        val viewModel = AsistenViewModel(AsistenPalsu())
        assertEquals(AsistenUiState.Awal, viewModel.state)
    }

    @Test
    fun permintaanBerhasilMenampilkanSaran() = runTest {
        val saran = SaranLaporan(
            kategori = "Tugas kuliah",
            urgensi = "Sedang",
            ringkasanTindakan = "Susun jadwal pengerjaan."
        )
        val viewModel = AsistenViewModel(AsistenPalsu(saran))

        viewModel.mintaSaran("Laporan", "Buat laporan kegiatan")

        assertEquals(AsistenUiState.Berhasil(saran), viewModel.state)
    }

    @Test
    fun permintaanGagalMenampilkanGagal() = runTest {
        val viewModel = AsistenViewModel(AsistenGagal())

        viewModel.mintaSaran("Laporan", "Buat laporan kegiatan")

        assertEquals(
            AsistenUiState.Gagal("Layanan AI sedang tidak tersedia"),
            viewModel.state
        )
    }
}

@Composable
private fun FormLaporanUi() {
    var form by remember { mutableStateOf(FormLaporanUiState()) }
    var terkirim by remember { mutableStateOf(false) }

    Column {
        OutlinedTextField(
            value = form.judul,
            onValueChange = { form = form.copy(judul = it) },
            label = { Text("Judul") },
            modifier = Modifier.testTag("judul")
        )
        OutlinedTextField(
            value = form.lokasi,
            onValueChange = { form = form.copy(lokasi = it) },
            label = { Text("Lokasi") },
            modifier = Modifier.testTag("lokasi")
        )
        OutlinedTextField(
            value = form.deskripsi,
            onValueChange = { form = form.copy(deskripsi = it) },
            label = { Text("Deskripsi") },
            modifier = Modifier.testTag("deskripsi")
        )
        Button(
            onClick = { terkirim = true },
            enabled = form.bisaKirim
        ) {
            Text("Kirim")
        }
        if (terkirim) {
            Text("Laporan terkirim")
        }
    }
}

class FormLaporanUiTest {
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun formDapatDiisiDanDikirim() = runComposeUiTest {
        setContent { FormLaporanUi() }

        onNodeWithTag("judul").performTextInput("Tugas kelompok")
        onNodeWithTag("lokasi").performTextInput("Gedung A")
        onNodeWithTag("deskripsi").performTextInput("Menyusun laporan")
        onNodeWithText("Kirim").performClick()

        onNodeWithText("Laporan terkirim").assertIsDisplayed()
    }
}
