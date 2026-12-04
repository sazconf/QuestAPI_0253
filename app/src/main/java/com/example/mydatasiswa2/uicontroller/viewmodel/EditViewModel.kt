package com.example.mydatasiswa2.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydatasiswa2.modeldata.DetailSiswa
import com.example.mydatasiswa2.modeldata.UIStateSiswa
import com.example.mydatasiswa2.modeldata.toDataSiswa
import com.example.mydatasiswa2.modeldata.toUiStateSiswa
import com.example.mydatasiswa2.repositori.RepositoryDataSiswa
import com.example.mydatasiswa2.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch
import retrofit2.Response

/**
 * ViewModel for loading, validating, and updating an existing Siswa record.
 */
class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    init {
        viewModelScope.launch {
            try {
                uiStateSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa)
                    .toUiStateSiswa(true)
            } catch (e: Exception) {
                println("Gagal memuat data siswa : ${e.message}")
            }
        }
    }

    /**
     * Updates the form UI state and re-evaluates input validity.
     */
    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa =
            UIStateSiswa(detailSiswa = detailSiswa, isEntryValid = validasiInput(detailSiswa))
    }

    private fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    /**
     * Submits the edited Siswa data to the backend repository.
     */
    suspend fun editSatuSiswa() {
        if (validasiInput(uiStateSiswa.detailSiswa)) {
            try {
                val call: Response<Void> =
                    repositoryDataSiswa.editSatuSiswa(idSiswa, uiStateSiswa.detailSiswa.toDataSiswa())
                if (call.isSuccessful) {
                    println("Update Sukses : ${call.message()}")
                } else {
                    println("Update Error : ${call.errorBody()}")
                }
            } catch (e: Exception) {
                println("Update Exception : ${e.message}")
            }
        }
    }
}
