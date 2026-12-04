package com.example.mydatasiswa2.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydatasiswa2.modeldata.DataSiswa
import com.example.mydatasiswa2.repositori.RepositoryDataSiswa
import com.example.mydatasiswa2.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

/**
 * Represents the UI state for the Siswa detail screen.
 */
sealed interface StatusUIDetail {
    data class Success(val satusiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

/**
 * ViewModel for loading and deleting a single Siswa record.
 */
class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {
    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])
    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }

    /**
     * Fetches the detail of the selected Siswa from the repository.
     */
    fun getSatuSiswa() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = try {
                StatusUIDetail.Success(satusiswa = repositoryDataSiswa.getSatuSiswa(idSiswa))
            } catch (_: IOException) {
                StatusUIDetail.Error
            } catch (_: HttpException) {
                StatusUIDetail.Error
            } catch (_: Exception) {
                StatusUIDetail.Error
            }
        }
    }

    /**
     * Deletes the currently selected Siswa from the backend.
     */
    suspend fun hapusSatuSiswa() {
        try {
            val resp: Response<Void> = repositoryDataSiswa.hapusSatuSiswa(idSiswa)
            if (resp.isSuccessful) {
                println("Sukses Hapus Data : ${resp.message()}")
            } else {
                println("Gagal Hapus Data : ${resp.errorBody()}")
            }
        } catch (e: Exception) {
            println("Error Hapus Data : ${e.message}")
        }
    }
}
