package com.example.fish_pendapat

import android.Manifest
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast

import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fish_pendapat.Note.FragmentNotes
import com.example.fish_pendapat.data.api.imgApiClient
import com.example.fish_pendapat.databinding.ActivityEwalletBinding
import com.example.fish_pendapat.photo.PhotoAdapter
import com.example.fish_pendapat.utils.PermissionHelper
import com.example.fish_pendapat.utils.ReminderHelper
import kotlinx.coroutines.launch
import java.util.Calendar


class EwalletActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEwalletBinding
    private lateinit var customToolbarTitle: TextView

    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                Toast.makeText(this, "Notifikasi diizinkan", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Notifikasi ditolak", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (PermissionHelper.isNotificationPermissionRequired()) {
            val permission = Manifest.permission.POST_NOTIFICATIONS
            if (!PermissionHelper.hasPermission(this, permission)) {
                PermissionHelper.requestPermission(
                    notificationPermissionLauncher,
                    permission
                )
            }
        }

        enableEdgeToEdge()

        binding = ActivityEwalletBinding.inflate(layoutInflater)
        setContentView(binding.root)

        customToolbarTitle = binding.toolbar.findViewById(R.id.toolbar_title)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        supportActionBar?.setDisplayHomeAsUpEnabled(false)
        loadPhoto()
        ViewCompat.setOnApplyWindowInsetsListener(binding.appBarLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // Beri padding atas pada AppBarLayout setinggi status bar
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, v.paddingBottom)
            insets


        }


        binding.btnVoucher.setOnClickListener {
            showFragment(FragmentVoucher(), "My Voucher")
        }
        binding.btnInternet.setOnClickListener {
            showFragment(FragmentInternet(), "Bayar Internet")
        }
        binding.btnTopUp.setOnClickListener {
            showFragment(FragmentTopup(), "Top Up Balance")
        }
        binding.btnTf.setOnClickListener {
            val calendar = Calendar.getInstance().apply {
                add(Calendar.MINUTE, 1)
            }

            ReminderHelper.setReminder(
                context = this,
                hour = calendar.get(Calendar.HOUR_OF_DAY),
                minute = calendar.get(Calendar.MINUTE),
                title = "Reminder",
                message = "Anda masih memiliki transaksi yang belum selesai!",
                targetActivity = TransferActivity::class.java
            )
            val intent = Intent(this, TransferActivity::class.java)
            startActivity(intent)
        }
        binding.imgNotification.setOnClickListener {
            tampilkanDialogLogout()
        }
        binding.btnHistory.setOnClickListener {
            // Sembunyikan dashboard
            binding.dashboardContentGroup.visibility = View.GONE

            // Tampilkan fragment container
            binding.fragmentContainer.visibility = View.VISIBLE

            // Load FragmentNotes untuk menampilkan history transfer
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, FragmentNotes())
                .addToBackStack(null)
                .commit()
        }

        val backPressedCallback = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() {
                supportFragmentManager.popBackStack()
            }
        }
        onBackPressedDispatcher.addCallback(this, backPressedCallback)
        supportFragmentManager.addOnBackStackChangedListener {
            val stackCount = supportFragmentManager.backStackEntryCount
            backPressedCallback.isEnabled = stackCount > 0
            if (stackCount == 0) {
                showDashboard()
            }
        }
    }

    private fun tampilkanDialogLogout() {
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

    private fun showFragment(fragment: Fragment, title: String) {
        binding.dashboardContentGroup.visibility = View.GONE
        binding.fragmentContainer.visibility = View.VISIBLE

        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()

        binding.appBarLayout.setExpanded(false, true)

        binding.headerContent.visibility = View.GONE

        customToolbarTitle.text = title
        customToolbarTitle.visibility = View.VISIBLE

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun showDashboard() {
        binding.dashboardContentGroup.visibility = View.VISIBLE
        binding.fragmentContainer.visibility = View.GONE

        binding.appBarLayout.setExpanded(true, true)

        binding.headerContent.visibility = View.VISIBLE

        customToolbarTitle.visibility = View.GONE

        supportActionBar?.setDisplayHomeAsUpEnabled(false)

        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, HomeFragment())
            .commit()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun loadPhoto() {
        lifecycleScope.launch {
            try {
                val response = imgApiClient.apiService.getPhotos()
                val adapter = PhotoAdapter(response.hits)
                binding.rvGallery.adapter = adapter
                binding.rvGallery.layoutManager = LinearLayoutManager(this@EwalletActivity)

            } catch (e: Exception) {
                Toast.makeText(this@EwalletActivity, "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
            }
        }
    }

}