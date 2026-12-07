package com.example.catatankuliah.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CatatanDao {
    @Query("SELECT * FROM catatan ORDER BY dibuat_pada DESC")
    fun amatiSemua(): Flow<List<Catatan>>

    @Query("SELECT * FROM catatan WHERE id = :id")
    suspend fun cariById(id: Int): Catatan?

    @Insert
    suspend fun sisipkan(catatan: Catatan): Long

    @Update
    suspend fun perbarui(catatan: Catatan)

    @Delete
    suspend fun hapus(catatan: Catatan)

    @Query("DELETE FROM catatan WHERE id = :id")
    suspend fun hapusById(id: Int)
}
