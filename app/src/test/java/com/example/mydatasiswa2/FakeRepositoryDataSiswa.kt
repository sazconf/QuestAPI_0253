package com.example.mydatasiswa2

import com.example.mydatasiswa2.modeldata.DataSiswa
import com.example.mydatasiswa2.repositori.RepositoryDataSiswa
import retrofit2.Response

class FakeRepositoryDataSiswa(
    initialData: List<DataSiswa> = emptyList()
) : RepositoryDataSiswa {
    private val items = initialData.toMutableList()
    var lastPosted: DataSiswa? = null
    var lastEditedId: Int? = null
    var lastEditedData: DataSiswa? = null
    var lastDeletedId: Int? = null

    override suspend fun getDataSiswa(): List<DataSiswa> = items.toList()

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> {
        lastPosted = dataSiswa
        items.add(dataSiswa)
        return Response.success(null)
    }

    override suspend fun getSatuSiswa(id: Int): DataSiswa {
        return items.first { it.id == id }
    }

    override suspend fun editSatuSiswa(id: Int, dataSiswa: DataSiswa): Response<Void> {
        lastEditedId = id
        lastEditedData = dataSiswa
        val index = items.indexOfFirst { it.id == id }
        if (index >= 0) {
            items[index] = dataSiswa.copy(id = id)
        }
        return Response.success(null)
    }

    override suspend fun hapusSatuSiswa(id: Int): Response<Void> {
        lastDeletedId = id
        items.removeAll { it.id == id }
        return Response.success(null)
    }
}
