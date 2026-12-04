package com.example.mydatasiswa2.apiservice

import com.example.mydatasiswa2.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {
    /**
     * Endpoint to fetch the list of Siswa.
     */
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    /**
     * Endpoint to insert a new Siswa.
     */
    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa): retrofit2.Response<Void>

    @GET("baca1Teman.php")
    suspend fun getSatuSiswa(@Query("id") id: Int): DataSiswa

    @PUT("editTM.php")
    suspend fun editSatuSiswa(@Query("id") id: Int, @Body dataSiswa: DataSiswa): retrofit2.Response<Void>

    @DELETE("deleteTM.php")
    suspend fun hapusSatuSiswa(@Query("id") id: Int): retrofit2.Response<Void>
}
