package com.example.mydatasiswa2.repositori

import com.example.mydatasiswa2.apiservice.ServiceApiSiswa
import com.example.mydatasiswa2.modeldata.DataSiswa

interface RepositoryDataSiswa {
    /** Fetch all Siswa data */
    suspend fun getDataSiswa(): List<DataSiswa>
    /** Insert a new Siswa */
    suspend fun postDataSiswa(dataSiswa: DataSiswa): retrofit2.Response<Void>
    /** Fetch a single Siswa by ID */
    suspend fun getSatuSiswa(id: Int): DataSiswa
    /** Update an existing Siswa by ID */
    suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): retrofit2.Response<Void>
    /** Delete an existing Siswa by ID */
    suspend fun hapusSatuSiswa(id: Int): retrofit2.Response<Void>
}

class JaringanRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa
) : RepositoryDataSiswa {
    override suspend fun getDataSiswa(): List<DataSiswa> =
        serviceApiSiswa.getSiswa()
    override suspend fun postDataSiswa(dataSiswa: DataSiswa): retrofit2.Response<Void> =
        serviceApiSiswa.postSiswa(dataSiswa)
    override suspend fun getSatuSiswa(id: Int): DataSiswa =
        serviceApiSiswa.getSatuSiswa(id)
    override suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): retrofit2.Response<Void> =
        serviceApiSiswa.editSatuSiswa(id, dataSiswa)
    override suspend fun hapusSatuSiswa(id: Int): retrofit2.Response<Void> =
        serviceApiSiswa.hapusSatuSiswa(id)
}
