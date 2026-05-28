package com.example.fish_pendapat

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.fish_pendapat.Welcome.WelcomeMessageActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashScreenActivity : AppCompatActivity() {

    private val PREF_NAME = "user_pref"
    private val KEY_IS_LOGIN = "isLogin"
    private val KEY_SEEN_WELCOME = "has_seen_welcome"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(R.layout.activity_splash_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        lifecycleScope.launch {
            delay(2000)

            val sharedPref = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
            val isLogin = sharedPref.getBoolean(KEY_IS_LOGIN, false)
            val hasSeenWelcome = sharedPref.getBoolean(KEY_SEEN_WELCOME, false)

            val intent: Intent

            if (!hasSeenWelcome) {
                intent = Intent(this@SplashScreenActivity, WelcomeMessageActivity::class.java)
            } else if (isLogin) {
                intent = Intent(this@SplashScreenActivity, BaseActivity::class.java)
            } else {
                intent = Intent(this@SplashScreenActivity, LoginActivity::class.java)
            }
            startActivity(intent)
            finish()
        }
    }
}