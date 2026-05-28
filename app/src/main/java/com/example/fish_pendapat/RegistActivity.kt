package com.example.fish_pendapat

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fish_pendapat.databinding.ActivityRegistBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class RegistActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegistBinding
    private val calendar = Calendar.getInstance()
    private var selectedDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRegistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Date Picker
        binding.date.setOnClickListener {
            showDatePicker()
        }

        // Link to Login
        binding.tvLoginLink.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Register Button
        binding.regist.setOnClickListener {
            val nama = binding.etnama.text.toString().trim()
            val username = binding.usn.text.toString().trim()
            val password = binding.password.text.toString().trim()
            val confirmPassword = binding.CPassword.text.toString().trim()
            val agama = binding.agama.selectedItem.toString().trim()

            // Get selected gender
            val gender = when (binding.radioGroupGender.checkedRadioButtonId) {
                R.id.lk -> "Laki-laki"
                R.id.pr -> "Perempuan"
                else -> ""
            }

            // Validation
            if (nama.isEmpty()) {
                binding.etnama.error = "Nama harus diisi"
                binding.etnama.requestFocus()
                return@setOnClickListener
            }

            if (selectedDate.isEmpty()) {
                Toast.makeText(this, "Pilih tanggal lahir terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (gender.isEmpty()) {
                Toast.makeText(this, "Pilih jenis kelamin terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (agama.isEmpty() || agama == "Pilih Agama") {
                Toast.makeText(this, "Pilih agama terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (username.isEmpty()) {
                binding.usn.error = "Username harus diisi"
                binding.usn.requestFocus()
                return@setOnClickListener
            }

            if (username.length < 4) {
                binding.usn.error = "Username minimal 4 karakter"
                binding.usn.requestFocus()
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                binding.password.error = "Password harus diisi"
                binding.password.requestFocus()
                return@setOnClickListener
            }

            if (password.length < 6) {
                binding.password.error = "Password minimal 6 karakter"
                binding.password.requestFocus()
                return@setOnClickListener
            }

            if (confirmPassword.isEmpty()) {
                binding.CPassword.error = "Konfirmasi password harus diisi"
                binding.CPassword.requestFocus()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                binding.CPassword.error = "Password tidak sesuai"
                binding.CPassword.requestFocus()
                Toast.makeText(this, "Password tidak sesuai!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save to SharedPreferences
            val editor = sharedPref.edit()
            editor.putBoolean("isRegistered", true)
            editor.putString("username", username)
            editor.putString("password", password)
            editor.putString("nama", nama)
            editor.putString("tanggalLahir", selectedDate)
            editor.putString("gender", gender)
            editor.putString("agama", agama)
            editor.apply()

            Toast.makeText(this, "Registrasi Berhasil! Silahkan login.", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun showDatePicker() {
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                calendar.set(Calendar.YEAR, year)
                calendar.set(Calendar.MONTH, month)
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)

                val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
                selectedDate = dateFormat.format(calendar.time)
                binding.date.text = selectedDate
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        // Set max date to today (user cannot select future date)
        datePickerDialog.datePicker.maxDate = System.currentTimeMillis()

        datePickerDialog.show()
    }
}