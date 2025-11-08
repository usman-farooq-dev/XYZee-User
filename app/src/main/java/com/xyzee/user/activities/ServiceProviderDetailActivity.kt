package com.xyzee.user.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.xyzee.user.R
import com.xyzee.user.adapters.ProviderReviewsAdapter
import com.xyzee.user.databinding.ActivityServiceProviderDetailBinding

class ServiceProviderDetailActivity : AppCompatActivity() {

    private val binding : ActivityServiceProviderDetailBinding by lazy {
        ActivityServiceProviderDetailBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setListener()
        setAdapter()
    }

    private fun setListener() {
        binding.backIV.setOnClickListener { onBackPressed() }

        binding.bookNowBtn.setOnClickListener {
            startActivity(Intent(this, BookServiceProviderActivity::class.java))
        }

        binding.chatIV.setOnClickListener {
            startActivity(Intent(this, ConversationActivity::class.java))
        }

    }

    private fun setAdapter() {
        binding.reviewRV.layoutManager = LinearLayoutManager(this)
        binding.reviewRV.adapter = ProviderReviewsAdapter(this, arrayListOf())
    }
}