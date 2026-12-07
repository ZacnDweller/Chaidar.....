package com.example.catatankuliah.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.catatankuliah.data.Catatan
import com.example.catatankuliah.data.CatatanRepository
import com.example.catatankuliah.data.CatatanDatabase
import com.example.catatankuliah.data.PengaturanDataStore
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
class CatatanViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CatatanRepository(
        CatatanDatabase.getDatabase(application).catatanDao()
    )
    private val pengaturan = PengaturanDataStore(application)

    // MutableStateFlow internal untuk memutakhirkan state UI secara reaktif
    private val _uiState = MutableStateFlow(CatatanUiState())

    // StateFlow publik read-only yang diobservasi oleh Composable UI
    val uiState: StateFlow<CatatanUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.catatan.collect { daftar ->
                _uiState.update {
                    it.copy(daftar = daftar, sedangMemuat = false)
                }
            }
        }
        viewModelScope.launch {
            pengaturan.namaPengguna.collect { nama ->
                _uiState.update { it.copy(namaPengguna = nama, namaInput = nama) }
            }
        }
        viewModelScope.launch {
            pengaturan.tampilkanIsi.collect { tampilkan ->
                _uiState.update { it.copy(tampilkanIsi = tampilkan) }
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
            is CatatanEvent.MulaiUbah -> mulaiUbah(event.catatan)
            CatatanEvent.BatalUbah -> bersihkanForm()
            is CatatanEvent.NamaBerubah ->
                _uiState.update { it.copy(namaInput = event.nilai) }
            CatatanEvent.SimpanNama -> simpanNama()
            is CatatanEvent.TampilkanIsiBerubah -> simpanTampilkanIsi(event.nilai)
        }
    }

    private fun simpan() {
        val sekarang = _uiState.value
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
            val sedangDiedit = sekarang.catatanSedangDiedit
            if (sedangDiedit == null) {
                repository.tambah(judul, jenis, lokasi, isi, status)
            } else {
                repository.perbarui(
                    sedangDiedit.copy(
                        judul = judul,
                        jenis = jenis,
                        lokasi = lokasi,
                        isi = isi,
                        status = status
                    )
                )
            }
            _uiState.update {
                it.copy(
                    judulInput = "",
                    jenisInput = "",
                    lokasiInput = "",
                    isiInput = "",
                    statusInput = "",
                    catatanSedangDiedit = null,
                    pesan = if (sedangDiedit == null) "Catatan tersimpan" else "Catatan diperbarui"
                )
            }
        }
    }

    private fun hapus(id: Int) {
        viewModelScope.launch {
            repository.hapus(id)
        }
    }

    private fun mulaiUbah(catatan: Catatan) {
        _uiState.update {
            it.copy(
                judulInput = catatan.judul,
                jenisInput = catatan.jenis,
                lokasiInput = catatan.lokasi,
                isiInput = catatan.isi,
                statusInput = catatan.status,
                catatanSedangDiedit = catatan,
                pesan = null
            )
        }
    }

    private fun bersihkanForm() {
        _uiState.update {
            it.copy(
                judulInput = "",
                jenisInput = "",
                lokasiInput = "",
                isiInput = "",
                statusInput = "",
                catatanSedangDiedit = null,
                pesan = null
            )
        }
    }

    private fun simpanNama() {
        val nama = _uiState.value.namaInput
        viewModelScope.launch {
            pengaturan.simpanNama(nama)
        }
    }

    private fun simpanTampilkanIsi(tampilkan: Boolean) {
        viewModelScope.launch {
            pengaturan.simpanTampilkanIsi(tampilkan)
        }
    }
}
