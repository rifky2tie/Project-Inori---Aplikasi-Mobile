package com.example.fish_pendapat

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.fish_pendapat.databinding.ActivityTransactionSuccessBinding
import com.example.fish_pendapat.utils.NotificationHelper
import com.example.fish_pendapat.utils.QrUtil
import com.example.fish_pendapat.utils.QrUtil.generateQrCode
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*


class TransactionSuccessActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTransactionSuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTransactionSuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        displayTransactionData()



        binding.btnHome.setOnClickListener {
            // Kembali ke WelcomeActivity
            val intent = Intent(this, EwalletActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
        binding.btnScanQr.setOnClickListener {
            val intent = Intent(this, ScanQrActivity::class.java)
            startActivity(intent)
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

    private fun displayTransactionData() {

        // Ambil data dari Intent
        val bankName = intent.getStringExtra("BANK") ?: "-"
        val accountNumber = intent.getStringExtra("ACCOUNT") ?: "-"
        val nominal = intent.getDoubleExtra("NOMINAL", 0.0)
        val recipient = intent.getStringExtra("RECIPIENT") ?: "-"
        val transactionId = intent.getStringExtra("TRANSACTION_ID") ?: "-"
        val qrData = intent.getStringExtra("QR_DATA") ?: ""

        // Set data ke view
        binding.apply {
            tvNominal.text = formatCurrency(nominal)
            tvRecipient.text = recipient
            tvBankDestination.text = bankName
            tvAccountNumber.text = accountNumber
            tvTransactionId.text = transactionId

            imgQrCode.setImageBitmap(
                QrUtil.generateQrCode(qrData)
            )
        }
    }

    private fun formatCurrency(amount: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
        return format.format(amount)
    }



    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}