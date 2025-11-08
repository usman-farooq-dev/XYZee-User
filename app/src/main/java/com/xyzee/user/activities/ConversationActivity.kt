package com.xyzee.user.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.xyzee.user.R
import com.xyzee.user.adapters.ConversationAdapter
import com.xyzee.user.databinding.ActivityConversationBinding

class ConversationActivity : AppCompatActivity() {

    private val binding : ActivityConversationBinding by lazy {
        ActivityConversationBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setAdapter()
        setListener()

    }

    private fun setAdapter() {
        binding.chatRV.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, true)
        binding.chatRV.adapter = ConversationAdapter(this, arrayListOf())
    }

    private fun setListener() {
        binding.backIV.setOnClickListener {
            finish()
        }
    }
}