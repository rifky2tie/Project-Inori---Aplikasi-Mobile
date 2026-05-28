package com.example.fish_pendapat

import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fish_pendapat.Wiki.WikiActivity
import com.example.fish_pendapat.databinding.ActivityDashboardBinding
import com.google.android.material.snackbar.Snackbar

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvAllProjects.setOnClickListener {
            val intent = Intent(this, EwalletActivity::class.java)
            intent.putExtra("judul", "E-Wallet")
            intent.putExtra("deskripsi", "Halaman untuk melihat data e-wallet kamu.")
            startActivity(intent)
            finish()
        }

        binding.btnWiki.setOnClickListener {
            val intent = Intent(this, WikiActivity::class.java)
            intent.putExtra("judul", "E-Wallet")
            intent.putExtra("deskripsi", "Halaman untuk melihat data e-wallet kamu.")
            startActivity(intent)
            finish()
        }

        binding.tvActiveProjects.setOnClickListener {
            val intent = Intent(this, TokenActivity::class.java)
            intent.putExtra("judul", "Token Listrik")
            intent.putExtra("deskripsi", "Halaman untnuk pembelian token listrik.")
            startActivity(intent)
            finish()
        }

        binding.tvAllUsers.setOnClickListener {
            val intent = Intent(this, RumusActivity::class.java)
            intent.putExtra("judul", "Rumus Matematika")
            intent.putExtra("deskripsi", "Kumpulan rumus matematika dasar.")
            startActivity(intent)
            finish()
        }
        binding.btnLogout.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Konfirmasi Logout")
                .setMessage("Apakah Anda yakin ingin keluar?")
                .setPositiveButton("Ya") { dialog, _ ->


                    val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

                    val editor = sharedPref.edit()
                    editor.clear()
                    editor.apply()

                    dialog.dismiss()

                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()

                }
                .setNegativeButton("Tidak") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }


    }
}
