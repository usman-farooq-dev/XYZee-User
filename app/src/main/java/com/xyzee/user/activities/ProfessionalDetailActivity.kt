package com.xyzee.user.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xyzee.user.R
import com.xyzee.user.databinding.ActivityProfessionalDetailBinding

class ProfessionalDetailActivity : AppCompatActivity() {

    private val binding : ActivityProfessionalDetailBinding by lazy {
        ActivityProfessionalDetailBinding.inflate(layoutInflater)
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

        binding.chatIV.setOnClickListener {
            startActivity(Intent(this, ConversationActivity::class.java))
        }

    }
}