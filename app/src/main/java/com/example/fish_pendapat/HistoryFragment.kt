package com.example.fish_pendapat

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import com.example.fish_pendapat.databinding.FragmentHistoryBinding // Pastikan binding ini tergenerate
import java.text.SimpleDateFormat
import java.util.Locale

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    // Data dummy untuk riwayat transaksi
    private val transactionList = listOf(
        TransactionModel(
            title = "Junaedi", description = "QR Payment", date = ("5 Jul 2023"),
            amount = "-Rp75.000", status = "Success", iconResId = R.drawable.ic_qr // Ganti dengan ikon QR Anda
        ),
        TransactionModel(
            title = "Junaedi", description = "Bank Transfer", date = "5 Jul 2023",
            amount = "-Rp115.000", status = "Success", iconResId = R.drawable.tf // Ganti dengan ikon Transfer Anda
        ),
        TransactionModel(
            title = "Junaedi", description = "Top Up", date = "5 Jul 2023",
            amount = "+Rp345.000", status = "Success", iconResId = R.drawable.topup // Ganti dengan ikon Top Up Anda
        ),
        TransactionModel(
            title = "Junaedi", description = "Sent to Friend", date = "5 Jul 2023",
            amount = "-Rp115.000", status = "Success", iconResId = R.drawable.ic_send // Ganti dengan ikon Send Anda
        ),
        TransactionModel(
            title = "Junaedi", description = "Bank Transfer", date = "5 Jul 2023",
            amount = "-Rp115.000", status = "Success", iconResId = R.drawable.tf
        )
        // Tambahkan data transaksi lain di sini
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.apply {
            title = "Transactional History"
        }

        // 1. Buat Adapter
        val adapter = TransactionAdapter(requireContext(), transactionList)

        // 2. Terapkan ke ListView
        // Pastikan ID ListView Anda adalah listTransactionItems di fragment_history.xml
        binding.listTransactionItems.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}