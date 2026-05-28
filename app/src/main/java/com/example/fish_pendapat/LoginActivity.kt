package com.example.fish_pendapat

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fish_pendapat.databinding.ActivityLoginBinding


class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        Log.e("onCreate", "LoginActivity dibuat pertama kali")
        super.onCreate(savedInstanceState)

        val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)

        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.kirim.setOnClickListener {
            val username = binding.Email.text.toString().trim()
            val password = binding.Password.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(this, "username dan Password harus diisi!", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            val usn = sharedPref.getString("username", false.toString())
            val pswd = sharedPref.getString("password", false.toString())

            if (username == password || username == (usn) || password == (pswd)) {
                Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()
                val editor = sharedPref.edit()
                editor.putBoolean("isLogin", true)
                editor.putString("username", username)
                editor.apply()
                val intent = Intent(this, BaseActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "username atau Password salah!", Toast.LENGTH_SHORT).show()

            }
        }

        binding.regist.setOnClickListener {
            val intent = Intent(this, RegistActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.Forgot.setOnClickListener {
            Toast.makeText(this, "Fitur Forgot Password belum tersedia", Toast.LENGTH_SHORT).show()
        }
    }
    override fun onStart() {
        super.onStart()
        Log.e("onStart", "onStart: LoginActivity terlihat di layar")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e("onDestroy", "LoginActivity dihapus dari stack")
    }
}
