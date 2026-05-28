package com.example.fish_pendapat

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils

import android.widget.TextView

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import com.example.fish_pendapat.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

            val textView4 = findViewById<TextView>(R.id.textView4)

            // Muat animasi dari folder res/anim/
            val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up)

            // Jalankan animasi pada TextView
            textView4.startAnimation(slideUp)

            return@setOnApplyWindowInsetsListener insets
        }

        binding.button3.setOnClickListener {

            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)

        }

        }
    }
