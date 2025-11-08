package com.xyzee.user.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.xyzee.user.R
import com.xyzee.user.adapters.NotificationAdapter
import com.xyzee.user.databinding.ActivityNotificationBinding

class NotificationActivity : AppCompatActivity() {

    private val binding : ActivityNotificationBinding by lazy {
        ActivityNotificationBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setAdapter()
        setListener()

    }

    private fun setAdapter() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = NotificationAdapter(this, arrayListOf())
    }
    private fun setListener() {
        binding.backIV.setOnClickListener {
            finish()
        }
    }
}