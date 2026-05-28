package com.example.fish_pendapat

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fish_pendapat.data.api.WordApiClient
import com.example.fish_pendapat.data.api.imgApiClient
import com.example.fish_pendapat.databinding.ActivityTokenBinding
import com.example.fish_pendapat.photo.PhotoAdapter
import kotlinx.coroutines.launch

class TokenActivity : AppCompatActivity() {
    private var currentIndex = 0
    private lateinit var binding: ActivityTokenBinding

    // Daftar harga token listrik
    private val hargaTokenList = listOf(
        "Rp 20.000",
        "Rp 50.000",
        "Rp 100.000",
        "Rp 200.000",
        "Rp 500.000",
        "Rp 1.000.000"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e("onCreate", "TokenActivity dibuat pertama kali")
        binding = ActivityTokenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinner()
        setupButtons()
        loadToken()
        loadPhoto()
    }

    override fun onStart() {
        super.onStart()
        Log.e("onStart", "onStart: TokenActivity terlihat di layar")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e("onDestroy", "TokenActivity dihapus dari stack")
    }

    private fun setupSpinner() {
        // Setup spinner untuk pilihan harga
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            hargaTokenList
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerHarga.adapter = adapter
    }

    private fun setupButtons() {
        // Tombol Continue untuk submit data token
        binding.btnContinue.setOnClickListener {
            submitToken()
        }

        // Tombol refresh data
        binding.btnRefresh.setOnClickListener {
            loadToken()
        }
    }

    private fun submitToken() {
        val customerId = binding.editCustomerId.text.toString().trim()
        val selectedNominal = binding.spinnerHarga.selectedItem.toString()

        // Validasi input
        if (customerId.isEmpty()) {
            binding.editCustomerId.error = "Customer ID tidak boleh kosong"
            binding.editCustomerId.requestFocus()
            Toast.makeText(this, "Please enter Customer ID", Toast.LENGTH_SHORT).show()
            return
        }

        if (customerId.length < 10) {
            binding.editCustomerId.error = "Customer ID minimal 10 digit"
            binding.editCustomerId.requestFocus()
            Toast.makeText(this, "Customer ID must be at least 10 digits", Toast.LENGTH_SHORT).show()
            return
        }

        // Konversi nominal dari "Rp 100.000" menjadi angka 100000
        val nominal = selectedNominal
            .replace("Rp ", "")
            .replace(".", "")
            .toIntOrNull() ?: 0

        // Simpan ke Supabase
        saveToSupabase(customerId, nominal, selectedNominal)
    }

    private fun saveToSupabase(customerId: String, nominal: Int, nominalText: String) {
        lifecycleScope.launch {
            try {
                // Tampilkan loading
                binding.btnContinue.isEnabled = false
                binding.btnContinue.text = "Processing..."

                // Buat object data untuk dikirim ke Supabase
                val tokenData = com.example.fish_pendapat.data.model.TokenRequest(
                    meter = customerId,
                    nominal = nominal,
                    customer_name = "Customer",
                    tarif_daya = "",
                    token = "",
                    kwh = ""
                )

                Log.d("API_REQUEST", "Sending data: $tokenData")

                // Kirim ke Supabase menggunakan POST
                val response = WordApiClient.api.insertToken(tokenData)

                Log.d("API_RESPONSE", "Response: $response")

                // Jika berhasil
                Toast.makeText(
                    this@TokenActivity,
                    "Token berhasil dibeli! Nominal: $nominalText",
                    Toast.LENGTH_LONG
                ).show()

                // Clear form
                binding.editCustomerId.text?.clear()
                binding.spinnerHarga.setSelection(0)

                // Refresh data
                loadToken()

            } catch (e: Exception) {
                Log.e("API_ERROR", "Error menyimpan token: ${e.message}")
                Log.e("API_ERROR", "Stack trace: ", e)
                Toast.makeText(
                    this@TokenActivity,
                    "Failed to process: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                // Kembalikan state button
                binding.btnContinue.isEnabled = true
                binding.btnContinue.text = "Continue"
            }
        }
    }

    private fun loadToken() {
        lifecycleScope.launch {
            try {
                binding.tvWord.text = "Loading..."

                val list = WordApiClient.api.getToken()

                Log.d("API_LOAD", "Loaded ${list.size} items")

                if (list.isNotEmpty()) {
                    if (currentIndex >= list.size) currentIndex = 0

                    val item = list[currentIndex]

                    binding.tvWord.text = buildString {
                        append("Meter: ${item.meter}\n")
                        if (item.customer_name.isNotEmpty()) {
                            append("Name: ${item.customer_name}\n")
                        }
                        if (item.tarif_daya.isNotEmpty()) {
                            append("Tarif: ${item.tarif_daya}\n")
                        }
                        if (item.token.isNotEmpty()) {
                            append("Token: ${item.token}\n")
                        }
                        if (item.kwh.isNotEmpty()) {
                            append("kWh: ${item.kwh}\n")
                        }
                        if (item.nominal != null && item.nominal > 0) {
                            append("Nominal: Rp ${formatRupiah(item.nominal)}")
                        }
                    }

                    currentIndex++

                } else {
                    binding.tvWord.text = "No data available"
                }
            } catch (e: Exception) {
                binding.tvWord.text = "Failed to load data"
                Log.e("API_ERROR", "Error loading token: ${e.message}")
                Log.e("API_ERROR", "Stack trace: ", e)
            }
        }
    }

    private fun formatRupiah(amount: Int): String {
        return String.format("%,d", amount).replace(',', '.')
    }

    private fun loadPhoto() {
        lifecycleScope.launch {
            try {
                val response = imgApiClient.apiService.getPhotos()
                val adapter = PhotoAdapter(response.hits)
                binding.rvGallery.adapter = adapter
                binding.rvGallery.layoutManager = LinearLayoutManager(this@TokenActivity)

            } catch (e: Exception) {
                Log.e("API_ERROR", "Error loading photos: ${e.message}")
            }
        }
    }
}