package com.xyzee.user.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xyzee.user.R
import com.xyzee.user.databinding.ActivityCompleteScheduleBinding

class CompleteScheduleActivity : AppCompatActivity() {

    private val binding : ActivityCompleteScheduleBinding by lazy {
        ActivityCompleteScheduleBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setListener()

    }

    private fun setListener() {
        binding.backIV.setOnClickListener {
            finish()
        }

        binding.bookNowBtn.setOnClickListener {
            startActivity(Intent(this, BookServiceProviderActivity::class.java))
        }

        binding.feedbackBtn.setOnClickListener {
            startActivity(Intent(this, RatingActivity::class.java))
        }
    }
}