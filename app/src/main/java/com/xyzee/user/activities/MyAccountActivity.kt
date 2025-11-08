package com.xyzee.user.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xyzee.user.R
import com.xyzee.user.databinding.ActivityMyAccountBinding

class MyAccountActivity : AppCompatActivity() {

    private val binding : ActivityMyAccountBinding by lazy {
        ActivityMyAccountBinding.inflate(layoutInflater)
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
    }
}