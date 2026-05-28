package com.example.fish_pendapat

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.fish_pendapat.Wiki.WikiActivity
import com.example.fish_pendapat.databinding.FragmentHomeBinding
import com.example.fish_pendapat.utils.ReminderHelper
import com.google.android.material.snackbar.Snackbar
import java.util.Calendar


class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Load user balance from SharedPreferences
        loadUserData()

        // E-Wallet Card Click
        binding.tvAllProjects.setOnClickListener {
            val intent = Intent(requireContext(), EwalletActivity::class.java)
            intent.putExtra("judul", "E-Wallet")
            intent.putExtra("deskripsi", "Halaman untuk melihat data e-wallet kamu.")
            startActivity(intent)
        }

        // Token Listrik Card Click
        binding.tvActiveProjects.setOnClickListener {
            val intent = Intent(requireContext(), TokenActivity::class.java)
            intent.putExtra("judul", "Token Listrik")
            intent.putExtra("deskripsi", "Halaman untuk pembelian token listrik.")
            startActivity(intent)
        }

        // Rumus Matematika Card Click
        binding.tvAllUsers.setOnClickListener {
            val intent = Intent(requireContext(), RumusActivity::class.java)
            intent.putExtra("judul", "Rumus Matematika")
            intent.putExtra("deskripsi", "Kumpulan rumus matematika dasar.")
            startActivity(intent)
        }

        // Wiki Card Click
        binding.btnwiki.setOnClickListener {
            val intent = Intent(requireContext(), WikiActivity::class.java)
            intent.putExtra("judul", "Wiki")
            intent.putExtra("deskripsi", "Halaman informasi Wiki ONNX.")
            startActivity(intent)
        }

        // Top Up Button Click (NEW)
        binding.btnTopUp.setOnClickListener {
            Snackbar.make(binding.root, "Fitur Top Up akan segera hadir!", Snackbar.LENGTH_SHORT).show()

        }

        // Transfer Button Click (NEW)
        binding.btnTransfer.setOnClickListener {
            // Set reminder 1 menit dari sekarang
            val calendar = Calendar.getInstance().apply {
                add(Calendar.MINUTE, 1)
            }

            ReminderHelper.setReminder(
                context = requireContext(),
                hour = calendar.get(Calendar.HOUR_OF_DAY),
                minute = calendar.get(Calendar.MINUTE),
                title = "Reminder Transfer",
                message = "Anda masih memiliki transaksi yang belum selesai!",
                targetActivity = TransferActivity::class.java
            )

            // Buka TransferActivity
            val intent = Intent(requireContext(), TransferActivity::class.java)
            startActivity(intent)
        }

        // Notification Icon Click (NEW)
        binding.imgNotification.setOnClickListener {
            Snackbar.make(binding.root, "Tidak ada notifikasi baru", Snackbar.LENGTH_SHORT).show()
            // TODO: Navigate to notification activity
        }

        // Profile Image Click (NEW)
        binding.imgProfile.setOnClickListener {
            Snackbar.make(binding.root, "Buka halaman profil", Snackbar.LENGTH_SHORT).show()
            // TODO: Navigate to profile activity
        }

        // See All Recent Activity Click (NEW)
        binding.tvSeeAll.setOnClickListener {
            Snackbar.make(binding.root, "Menampilkan semua aktivitas", Snackbar.LENGTH_SHORT).show()
            // TODO: Navigate to activity history
        }

        // Recent Activity Card 1 Click (NEW)
        binding.cardActivity1.setOnClickListener {
            Snackbar.make(binding.root, "Detail Top Up E-Wallet", Snackbar.LENGTH_SHORT).show()
            // TODO: Show transaction detail
        }

        // Recent Activity Card 2 Click (NEW)
        binding.cardActivity2.setOnClickListener {
            Snackbar.make(binding.root, "Detail Pembelian Token Listrik", Snackbar.LENGTH_SHORT).show()
            // TODO: Show transaction detail
        }

        // Logout Button Click
        binding.btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun loadUserData() {
        val sharedPref = requireActivity().getSharedPreferences("user_pref", Context.MODE_PRIVATE)

        // Load username
        val username = sharedPref.getString("username", "User") ?: "User"
        binding.tvWelcome.text = "Hi, Rifky"

        // Load balance
        val balance = sharedPref.getLong("balance", 2453351)
        binding.tvBalance.text = formatCurrency(balance)
    }

    private fun formatCurrency(amount: Long): String {
        return "Rp ${String.format("%,d", amount).replace(',', '.')}"
    }


    private fun showLogoutConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Konfirmasi Logout")
            .setMessage("Apakah Anda yakin ingin keluar?")
            .setPositiveButton("Ya") { dialog, _ ->
                // Clear user session
                val sharedPref = requireActivity().getSharedPreferences("user_pref", Context.MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.clear()
                editor.apply()

                dialog.dismiss()

                // Navigate to login
                val intent = Intent(requireContext(), LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)

                requireActivity().finish()
            }
            .setNegativeButton("Tidak") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    override fun onResume() {
        super.onResume()
        // Refresh data when fragment is resumed
        loadUserData()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}