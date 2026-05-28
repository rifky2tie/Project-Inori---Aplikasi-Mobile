package com.example.fish_pendapat.Welcome

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fish_pendapat.BaseActivity
import com.example.fish_pendapat.LoginActivity
import com.example.fish_pendapat.R
import com.example.fish_pendapat.Welcome.Welcome1Fragment
import com.example.fish_pendapat.databinding.ActivityWelcomeMessageBinding

class WelcomeMessageActivity : AppCompatActivity() {

    private val PREF_NAME = "user_pref"
    private val KEY_IS_LOGIN = "isLogin"
    private val KEY_SEEN_WELCOME = "has_seen_welcome"

    private lateinit var binding: ActivityWelcomeMessageBinding

    private fun setWelcomeSeen() {
        val sharedPref = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putBoolean(KEY_SEEN_WELCOME, true)
            apply()
        }
    }

    fun navigateToNextScreen() {
        setWelcomeSeen()
        val sharedPref = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
        val isLogin = sharedPref.getBoolean(KEY_IS_LOGIN, false)

        val intent = if (isLogin) {
            Intent(this, BaseActivity::class.java)
        } else {
            Intent(this, LoginActivity::class.java)
        }

        startActivity(intent)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityWelcomeMessageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSkip.setOnClickListener {
            navigateToNextScreen()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val fragmentsList = listOf(Welcome1Fragment(), Welcome2Fragment(), Welcome3Fragment())
        val adapter = WelcomeFragmentAdapter(this, fragmentsList)
        binding.welcomeMessageViewPager.adapter = adapter
        binding.dotIndicator.attachTo(binding.welcomeMessageViewPager)

    }
}