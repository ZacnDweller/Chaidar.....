package com.example.catatankuliah.data

/**
 * Data class yang merepresentasikan entitas catatan kriminal.
 *
 * @property id Nomor identifikasi unik untuk setiap catatan.
 * @property judul Nama atau identitas kasus.
 * @property jenis Jenis tindak pidana.
 * @property lokasi Lokasi kejadian.
 * @property isi Kronologi atau keterangan kasus.
 * @property status Status penanganan kasus.
 */
data class Catatan(
    val id: Int,
    val judul: String,
    val jenis: String,
    val lokasi: String,
    val isi: String,
    val status: String
)
