package com.aptismaster.app.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.aptismaster.app.AptisApplication
import com.aptismaster.app.databinding.ActivitySplashBinding
import com.aptismaster.app.ui.main.MainActivity
import com.aptismaster.app.ui.onboarding.OnboardingActivity

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // Handle the splash screen transition.
        installSplashScreen()
        super.onCreate(savedInstanceState)
        
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Delay for a short duration to show branding then navigate
        Handler(Looper.getMainLooper()).postDelayed({
            checkOnboardingAndNavigate()
        }, 2000)
    }

    private fun checkOnboardingAndNavigate() {
        val prefs = AptisApplication.instance.preferenceManager
        if (prefs.isFirstRun) {
            startActivity(Intent(this, OnboardingActivity::class.java))
        } else {
            startActivity(Intent(this, MainActivity::class.java))
        }
        finish()
    }
}
