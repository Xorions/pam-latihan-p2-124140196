package com.itera.pam.p11.latihanvideo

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
