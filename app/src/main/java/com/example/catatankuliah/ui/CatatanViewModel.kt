package com.example.catatankuliah.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catatankuliah.data.CatatanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * CatatanViewModel bertindak sebagai pengelola logika bisnis dan state layar.
 * Bertahan saat terjadi perubahan konfigurasi (seperti rotasi layar) dan otomatis dibersihkan saat layar ditutup.
 * Menggunakan [CatatanRepository] sebagai sumber data.
 */
class CatatanViewModel : ViewModel() {
    // Instance repository untuk mengakses data catatan
    private val repository = CatatanRepository()

    // MutableStateFlow internal untuk memutakhirkan state UI secara reaktif
    private val _uiState = MutableStateFlow(CatatanUiState())

    // StateFlow publik read-only yang diobservasi oleh Composable UI
    val uiState: StateFlow<CatatanUiState> = _uiState.asStateFlow()

    init {
        // Blok init berjalan saat ViewModel pertama kali dibuat.
        // Memuat data awal dan mendengarkan perubahan pada Flow repository.
        viewModelScope.launch {
            repository.muatAwal()
            repository.catatan.collect { daftar ->
                _uiState.update {
                    it.copy(daftar = daftar, sedangMemuat = false)
                }
            }
        }
    }

    /**
     * Fungsi utama penerima event (intent) dari UI.
     * Mengarahkan setiap [CatatanEvent] ke fungsi penanganan yang sesuai.
     */
    fun onEvent(event: CatatanEvent) {
        when (event) {
            is CatatanEvent.JudulBerubah ->
                _uiState.update { it.copy(judulInput = event.nilai, pesan = null) }
            is CatatanEvent.JenisBerubah ->
                _uiState.update { it.copy(jenisInput = event.nilai, pesan = null) }
            is CatatanEvent.LokasiBerubah ->
                _uiState.update { it.copy(lokasiInput = event.nilai, pesan = null) }
            is CatatanEvent.IsiBerubah ->
                _uiState.update { it.copy(isiInput = event.nilai, pesan = null) }
            is CatatanEvent.StatusBerubah ->
                _uiState.update { it.copy(statusInput = event.nilai, pesan = null) }
            CatatanEvent.Simpan -> simpan()
            is CatatanEvent.Hapus -> hapus(event.id)
        }
    }

    /**
     * Memvalidasi input dan menyimpan catatan baru ke dalam repository.
     */
    private fun simpan() {
        val sekarang = _uiState.value
        // Validasi: Nama kasus tidak boleh kosong
        if (sekarang.judulInput.isBlank()) {
            _uiState.update { it.copy(pesan = "Nama kasus tidak boleh kosong") }
            return
        }
        val judul = sekarang.judulInput.trim()
        val jenis = sekarang.jenisInput.trim()
        val lokasi = sekarang.lokasiInput.trim()
        val isi = sekarang.isiInput.trim()
        val status = sekarang.statusInput.trim()

        viewModelScope.launch {
            repository.tambah(judul, jenis, lokasi, isi, status)
            // Reset input field setelah berhasil menyimpan dan tampilkan pesan sukses
            _uiState.update {
                it.copy(
                    judulInput = "",
                    jenisInput = "",
                    lokasiInput = "",
                    isiInput = "",
                    statusInput = "",
                    pesan = "Catatan tersimpan"
                )
            }
        }
    }

    /**
     * Menghapus catatan dari repository berdasarkan ID.
     */
    private fun hapus(id: Int) {
        viewModelScope.launch {
            repository.hapus(id)
        }
    }
}
