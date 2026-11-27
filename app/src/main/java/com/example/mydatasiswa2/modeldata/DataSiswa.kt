package com.example.mydatasiswa2.modeldata

import kotlinx.serialization.Serializable

/**
 * Data class representing a Siswa (Student).
 * It is annotated with @Serializable for Retrofit JSON parsing.
 */
@Serializable
data class DataSiswa(
    val id: Int,
    val nama: String,
    val alamat: String,
    val telpon: String
)
