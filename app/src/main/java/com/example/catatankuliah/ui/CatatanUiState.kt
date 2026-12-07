package com.example.catatankuliah.ui

import com.example.catatankuliah.data.Catatan

/**
 * Data class yang menyimpan seluruh keadaan (State) UI untuk layar catatan pada waktu tertentu.
 * Menjadi representasi tunggal (Single Source of Truth) bagi komponen Composable untuk dirender.
 *
 * @property daftar Daftar objek [Catatan] yang saat ini tersimpan.
 * @property judulInput Nilai teks saat ini pada input field Judul.
 * @property jenisInput Jenis tindak pidana.
 * @property lokasiInput Lokasi kejadian.
 * @property isiInput Kronologi atau keterangan kasus.
 * @property statusInput Status penanganan kasus.
 * @property sedangMemuat Status apakah aplikasi sedang dalam proses memuat data awal.
 * @property pesan Pesan status atau umpan balik (feedback/error) bagi pengguna.
 */
data class CatatanUiState(
    val daftar: List<Catatan> = emptyList(),
    val judulInput: String = "",
    val jenisInput: String = "",
    val lokasiInput: String = "",
    val isiInput: String = "",
    val statusInput: String = "",
    val catatanSedangDiedit: Catatan? = null,
    val namaInput: String = "",
    val namaPengguna: String = "",
    val tampilkanIsi: Boolean = true,
    val sedangMemuat: Boolean = true,
    val pesan: String? = null
)
