package com.purrfect.theme.ui

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.purrfect.theme.R
import com.purrfect.theme.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.ivCatMascot.startAnimation(AnimationUtils.loadAnimation(this, R.anim.cat_bounce))
        val twinkle = AnimationUtils.loadAnimation(this, R.anim.paw_twinkle)
        binding.ivPawTopLeft.startAnimation(twinkle)
        binding.ivPawTopRight.startAnimation(twinkle)

        val entrance = AnimationUtils.loadAnimation(this, R.anim.fade_slide_up)
        binding.tvWelcomeTitle.startAnimation(entrance)
        binding.tvWelcomeSubtitle.startAnimation(entrance)
        binding.btnEnterApp.startAnimation(entrance)

        binding.btnEnterApp.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
