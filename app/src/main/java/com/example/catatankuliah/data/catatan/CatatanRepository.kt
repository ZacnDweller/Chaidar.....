package com.example.catatankuliah.data

import kotlinx.coroutines.flow.Flow

class CatatanRepository(private val catatanDao: CatatanDao) {
    val catatan: Flow<List<Catatan>> = catatanDao.amatiSemua()

    suspend fun tambah(
        judul: String,
        jenis: String,
        lokasi: String,
        isi: String,
        status: String
    ) {
        catatanDao.sisipkan(
            Catatan(
                judul = judul,
                jenis = jenis,
                lokasi = lokasi,
                isi = isi,
                status = status
            )
        )
    }

    suspend fun perbarui(catatan: Catatan) {
        catatanDao.perbarui(catatan)
    }

    suspend fun hapus(id: Int) {
        catatanDao.hapusById(id)
    }
}
