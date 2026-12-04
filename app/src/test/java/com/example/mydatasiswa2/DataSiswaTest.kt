package com.example.mydatasiswa2

import com.example.mydatasiswa2.modeldata.DataSiswa
import com.example.mydatasiswa2.modeldata.DetailSiswa
import com.example.mydatasiswa2.modeldata.toDataSiswa
import com.example.mydatasiswa2.modeldata.toDetailSiswa
import com.example.mydatasiswa2.modeldata.toUiStateSiswa
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DataSiswaTest {

    @Test
    fun detailSiswa_toDataSiswa_mapsAllFields() {
        val detail = DetailSiswa(
            id = 7,
            nama = "Budi Santoso",
            alamat = "Yogyakarta",
            telpon = "08123456789"
        )

        val result = detail.toDataSiswa()

        assertEquals(7, result.id)
        assertEquals("Budi Santoso", result.nama)
        assertEquals("Yogyakarta", result.alamat)
        assertEquals("08123456789", result.telpon)
    }

    @Test
    fun dataSiswa_toDetailSiswa_mapsAllFields() {
        val siswa = DataSiswa(
            id = 12,
            nama = "Siti Aminah",
            alamat = "Sleman",
            telpon = "08987654321"
        )

        val result = siswa.toDetailSiswa()

        assertEquals(12, result.id)
        assertEquals("Siti Aminah", result.nama)
        assertEquals("Sleman", result.alamat)
        assertEquals("08987654321", result.telpon)
    }

    @Test
    fun dataSiswa_toUiStateSiswa_setsValidityFlag() {
        val siswa = DataSiswa(
            id = 3,
            nama = "Hussain",
            alamat = "Bantul",
            telpon = "08111222333"
        )

        val defaultState = siswa.toUiStateSiswa()
        val validState = siswa.toUiStateSiswa(isEntryValid = true)

        assertFalse(defaultState.isEntryValid)
        assertTrue(validState.isEntryValid)
        assertEquals(siswa.toDetailSiswa(), validState.detailSiswa)
    }
}
