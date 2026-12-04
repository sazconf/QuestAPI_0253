package com.example.mydatasiswa2

import com.example.mydatasiswa2.apiservice.ServiceApiSiswa
import com.example.mydatasiswa2.modeldata.DataSiswa
import com.example.mydatasiswa2.repositori.JaringanRepositoryDataSiswa
import com.example.mydatasiswa2.uicontroller.route.DestinasiDetail
import com.example.mydatasiswa2.uicontroller.route.DestinasiEdit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.Response
import retrofit2.Retrofit

class RepositoryAndRoutesTest {

    private val testJson = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private class FakeServiceApiSiswa : ServiceApiSiswa {
        val data = mutableListOf(
            DataSiswa(id = 1, nama = "Andi", alamat = "Yogyakarta", telpon = "081111"),
            DataSiswa(id = 2, nama = "Budi", alamat = "Bantul", telpon = "082222")
        )

        override suspend fun getSiswa(): List<DataSiswa> = data.toList()

        override suspend fun postSiswa(dataSiswa: DataSiswa): Response<Void> {
            data.add(dataSiswa)
            return Response.success(null)
        }

        override suspend fun getSatuSiswa(id: Int): DataSiswa = data.first { it.id == id }

        override suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> {
            val idx = data.indexOfFirst { it.id == id }
            if (idx >= 0) data[idx] = dataSiswa.copy(id = id)
            return Response.success(null)
        }

        override suspend fun hapusSatuSiswa(id: Int): Response<Void> {
            data.removeAll { it.id == id }
            return Response.success(null)
        }
    }

    @Test
    fun jaringanRepository_crudOperations_delegateToApiService() = runBlocking {
        val repo = JaringanRepositoryDataSiswa(FakeServiceApiSiswa())

        assertEquals(2, repo.getDataSiswa().size)
        assertEquals("Andi", repo.getSatuSiswa(1).nama)

        val updated = DataSiswa(id = 1, nama = "Andi Pratama", alamat = "Sleman", telpon = "089999")
        assertTrue(repo.editSatuSiswa(1, updated).isSuccessful)
        assertEquals("Andi Pratama", repo.getSatuSiswa(1).nama)

        assertTrue(repo.hapusSatuSiswa(2).isSuccessful)
        assertEquals(1, repo.getDataSiswa().size)
    }

    @Test
    fun serviceApiSiswa_retrofitAnnotations_validateEagerly() {
        val retrofit = Retrofit.Builder()
            .baseUrl("http://10.0.2.2/umyTI/")
            .addConverterFactory(testJson.asConverterFactory("application/json".toMediaType()))
            .validateEagerly(true)
            .build()

        val service = retrofit.create(ServiceApiSiswa::class.java)
        assertNotNull(service)
    }

    @Test
    fun dataSiswa_lenientJsonDecoding_parsesPhpStringId() {
        val phpJson = """{"id":"42","nama":"Hussain","alamat":"Yogyakarta","telpon":"08123456"}"""

        val parsed = testJson.decodeFromString<DataSiswa>(phpJson)

        assertEquals(42, parsed.id)
        assertEquals("Hussain", parsed.nama)
    }

    @Test
    fun navigationDestinations_haveExpectedRoutesAndArgs() {
        assertEquals("detail_siswa/{idSiswa}", DestinasiDetail.routeWithArgs)
        assertEquals("item_edit/{idSiswa}", DestinasiEdit.routeWithArgs)
        assertEquals(DestinasiDetail.itemIdArg, DestinasiEdit.itemIdArg)
    }
}
