package com.xyzee.user.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.xyzee.user.R
import com.xyzee.user.adapters.ServiceProviderAdapter
import com.xyzee.user.databinding.ActivityCategoryDetailBinding

class CategoryDetailActivity : AppCompatActivity() {

    private val binding : ActivityCategoryDetailBinding by lazy {
        ActivityCategoryDetailBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setListener()
        setAdapter()

    }

    private fun setListener() {
        binding.backIV.setOnClickListener { onBackPressed() }
    }

    private fun setAdapter() {
        binding.providerRV.layoutManager = LinearLayoutManager(this)
        binding.providerRV.adapter = ServiceProviderAdapter(this, arrayListOf())
    }
}