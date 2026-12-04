package com.example.mydatasiswa2

import com.example.mydatasiswa2.modeldata.DetailSiswa
import com.example.mydatasiswa2.uicontroller.viewmodel.EntryViewModel
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EntryViewModelTest {

    @Test
    fun updateUiState_withBlankFields_marksEntryInvalid() {
        val viewModel = EntryViewModel(FakeRepositoryDataSiswa())

        viewModel.updateUiState(DetailSiswa(nama = "Ali", alamat = "", telpon = "08123"))

        assertFalse(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun updateUiState_withAllFieldsFilled_marksEntryValid() {
        val viewModel = EntryViewModel(FakeRepositoryDataSiswa())

        viewModel.updateUiState(
            DetailSiswa(nama = "Ali", alamat = "Yogyakarta", telpon = "0812345678")
        )

        assertTrue(viewModel.uiStateSiswa.isEntryValid)
    }

    @Test
    fun addSiswa_whenValid_postsDataToRepository() = runBlocking {
        val fakeRepo = FakeRepositoryDataSiswa()
        val viewModel = EntryViewModel(fakeRepo)
        viewModel.updateUiState(
            DetailSiswa(nama = "Hussain", alamat = "Sleman", telpon = "08123456789")
        )

        viewModel.addSiswa()

        assertEquals("Hussain", fakeRepo.lastPosted?.nama)
        assertEquals("Sleman", fakeRepo.lastPosted?.alamat)
        assertEquals("08123456789", fakeRepo.lastPosted?.telpon)
    }

    @Test
    fun addSiswa_whenInvalid_doesNotPostToRepository() = runBlocking {
        val fakeRepo = FakeRepositoryDataSiswa()
        val viewModel = EntryViewModel(fakeRepo)
        viewModel.updateUiState(DetailSiswa(nama = "", alamat = "Sleman", telpon = "08123"))

        viewModel.addSiswa()

        assertNull(fakeRepo.lastPosted)
    }
}
