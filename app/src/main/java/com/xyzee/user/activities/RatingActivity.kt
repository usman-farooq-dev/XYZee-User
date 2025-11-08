package com.xyzee.user.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xyzee.user.R
import com.xyzee.user.databinding.ActivityRatingBinding

class RatingActivity : AppCompatActivity() {

    private val binding : ActivityRatingBinding by lazy {
        ActivityRatingBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)


    }
}