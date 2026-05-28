package com.example.fish_pendapat

import android.Manifest
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.fish_pendapat.data.AppDatabase
import com.example.fish_pendapat.data.model.TicketRequest
import com.example.fish_pendapat.data.api.WordApiClient
import com.example.fish_pendapat.data.entity.TransferEntity
import com.example.fish_pendapat.databinding.ActivityTransferBinding
import com.example.fish_pendapat.utils.NotificationHelper
import com.example.fish_pendapat.utils.PermissionHelper
import com.example.fish_pendapat.utils.ReminderHelper
import com.example.fish_pendapat.utils.TransactionUtil.generateTransactionId
import kotlinx.coroutines.launch

class TransferActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTransferBinding
    private lateinit var db: AppDatabase
    private var selectedBank: String = ""
    private var isNotificationPermissionGranted = false

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            isNotificationPermissionGranted = isGranted
            if (isGranted) {
                Toast.makeText(this, "Notifikasi diizinkan", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    this,
                    "Notifikasi ditolak. Anda tidak akan menerima pemberitahuan transfer.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTransferBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (PermissionHelper.isNotificationPermissionRequired()) {
            val permission = Manifest.permission.POST_NOTIFICATIONS
            if (!PermissionHelper.hasPermission(this, permission)) {
                PermissionHelper.requestPermission(
                    notificationPermissionLauncher,
                    permission
                )
            }
        }

        checkNotificationPermission()

        // Inisialisasi DB
        db = AppDatabase.getInstance(this)

        // Setup UI
        setupSpinner()
        setupToolbar()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Logic tombol Continue
        binding.btnContinue.setOnClickListener {
            // Cancel reminder saat user klik Continue
            ReminderHelper.cancelReminder(this)
            saveTransfer()
        }
    }

    private fun checkNotificationPermission() {
        if (PermissionHelper.isNotificationPermissionRequired()) {
            val permission = Manifest.permission.POST_NOTIFICATIONS
            isNotificationPermissionGranted = PermissionHelper.hasPermission(this, permission)

            if (!isNotificationPermissionGranted) {
                PermissionHelper.requestPermission(
                    notificationPermissionLauncher,
                    permission
                )
            }
        } else {
            isNotificationPermissionGranted = true
        }
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.bank_list,
            R.layout.spinner_item
        )
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)
        binding.spinnerBank.adapter = adapter

        binding.spinnerBank.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position > 0) {
                    selectedBank = parent?.getItemAtPosition(position).toString()
                } else {
                    selectedBank = ""
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                selectedBank = ""
            }
        }
    }

    private fun saveTransfer() {
        val recipientName = binding.etRecipientName.text.toString().trim()
        val accountNumber = binding.etAccountNumber.text.toString().trim()
        val nominalStr = binding.etNominal.text.toString().trim()

        // Validasi
        when {
            recipientName.isEmpty() -> {
                binding.etRecipientName.error = "Recipient name required"
                binding.etRecipientName.requestFocus()
                return
            }
            selectedBank.isEmpty() || selectedBank == "Choose bank" -> {
                Toast.makeText(this, "Please select a bank", Toast.LENGTH_SHORT).show()
                return
            }
            accountNumber.isEmpty() -> {
                binding.etAccountNumber.error = "Account number required"
                binding.etAccountNumber.requestFocus()
                return
            }
            nominalStr.isEmpty() -> {
                binding.etNominal.error = "Nominal required"
                binding.etNominal.requestFocus()
                return
            }
        }

        // Konversi nominal ke Double
        val nominal = nominalStr.toDoubleOrNull()
        if (nominal == null || nominal <= 0) {
            binding.etNominal.error = "Invalid nominal"
            binding.etNominal.requestFocus()
            return
        }

        // Simpan ke database
        lifecycleScope.launch {
            try {
                val transactionId = generateTransactionId()

                val qrData = """
        {
          "transactionId":"$transactionId",
          "bank":"$selectedBank",
          "nominal":$nominal
        }
        """.trimIndent()

                // SIMPAN KE ROOM (LOCAL)
                val transfer = TransferEntity(
                    transactionId = transactionId,
                    bankName = selectedBank,
                    accountNumber = accountNumber,
                    nominal = nominal,
                    recipientName = recipientName,
                    createdAt = System.currentTimeMillis(),
                    qrData = qrData
                )
                db.transferDao().insert(transfer)

                // SIMPAN KE SUPABASE
                val ticket = TicketRequest(
                    transaction_id = transactionId,
                    bank_name = selectedBank,
                    account_number = accountNumber,
                    recipient_name = recipientName,
                    nominal = nominal
                )

                val response = WordApiClient.api.insertTicket(ticket)

                if (!response.isSuccessful) {
                    Log.e("SUPABASE", "Gagal simpan tiket")
                }

                NotificationHelper.showNotification(
                    this@TransferActivity,
                    "Transfer Berhasil!",
                    "Anda berhasil melakukan transfer ke $recipientName sebesar Rp${nominal}",
                    Intent(this@TransferActivity, TransactionSuccessActivity::class.java)
                )

                // PINDAH KE HALAMAN SUKSES
                val intent = Intent(this@TransferActivity, TransactionSuccessActivity::class.java)
                intent.putExtra("TRANSACTION_ID", transactionId)
                intent.putExtra("QR_DATA", qrData)
                intent.putExtra("NOMINAL", nominal)
                intent.putExtra("RECIPIENT", recipientName)
                intent.putExtra("BANK", selectedBank)
                intent.putExtra("ACCOUNT", accountNumber)
                startActivity(intent)
                finish()

            } catch (e: Exception) {
                Toast.makeText(
                    this@TransferActivity,
                    "Failed: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "Transfer"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }
        binding.toolbar.navigationIcon?.setTint(
            ContextCompat.getColor(this, R.color.white)
        )
    }

    override fun onSupportNavigateUp(): Boolean {
        // Cancel reminder saat user klik tombol back
        ReminderHelper.cancelReminder(this)
        finish()
        return true
    }

    override fun onBackPressed() {
        // Cancel reminder saat user klik tombol back device
        ReminderHelper.cancelReminder(this)
        super.onBackPressed()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Opsional: Cancel reminder saat activity di-destroy
        // Ini untuk memastikan reminder dibatalkan jika activity ditutup dengan cara lain
        ReminderHelper.cancelReminder(this)
    }
}