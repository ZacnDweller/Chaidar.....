package com.example.catatankuliah.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Data class yang merepresentasikan entitas catatan kriminal.
 *
 * @property id Nomor identifikasi unik untuk setiap catatan.
 * @property judul Nama atau identitas kasus.
 * @property jenis Jenis tindak pidana.
 * @property lokasi Lokasi kejadian.
 * @property isi Kronologi atau keterangan kasus.
 * @property status Status penanganan kasus.
 * @property dibuatPada Waktu catatan dibuat, dalam milidetik sejak epoch.
 */
@Entity(tableName = "catatan")
data class Catatan(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val jenis: String,
    val lokasi: String,
    val isi: String,
    val status: String,
    @ColumnInfo(name = "dibuat_pada")
    val dibuatPada: Long = System.currentTimeMillis()
)
