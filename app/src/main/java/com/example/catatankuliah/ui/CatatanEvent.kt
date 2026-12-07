package com.example.catatankuliah.ui

import com.example.catatankuliah.data.Catatan

/**
 * Sealed interface yang merepresentasikan seluruh interaksi atau tindakan (Event) pengguna pada antarmuka.
 * Mengikuti arsitektur MVI (Model-View-Intent / Unidirectional Data Flow), di mana UI
 * mengirimkan event ke ViewModel alih-alih mengubah state secara langsung.
 */
sealed interface CatatanEvent {
    /**
     * Event ketika teks pada input Judul berubah.
     */
    data class JudulBerubah(val nilai: String) : CatatanEvent

    data class JenisBerubah(val nilai: String) : CatatanEvent

    data class LokasiBerubah(val nilai: String) : CatatanEvent

    /**
     * Event ketika teks pada input kronologi berubah.
     */
    data class IsiBerubah(val nilai: String) : CatatanEvent

    data class StatusBerubah(val nilai: String) : CatatanEvent

    /**
     * Event ketika tombol Simpan ditekan untuk merekam catatan baru.
     */
    data object Simpan : CatatanEvent

    data class Hapus(val id: Int) : CatatanEvent

    data class MulaiUbah(val catatan: Catatan) : CatatanEvent

    data object BatalUbah : CatatanEvent

    data class NamaBerubah(val nilai: String) : CatatanEvent

    data object SimpanNama : CatatanEvent

    data class TampilkanIsiBerubah(val nilai: Boolean) : CatatanEvent
}
