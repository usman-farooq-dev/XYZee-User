package com.xyzee.user.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.xyzee.user.R
import com.xyzee.user.activities.NotificationActivity
import com.xyzee.user.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private val binding : FragmentHomeBinding by lazy {
        FragmentHomeBinding.inflate(layoutInflater)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View? {

        setListener()

        return binding.root
    }

    private fun setListener() {

        binding.notificationIV.setOnClickListener {
            startActivity(Intent(fragmentContext, NotificationActivity::class.java))
        }
    }


    private lateinit var fragmentContext: Context
    override fun onAttach(context: Context) {
        super.onAttach(context)
        fragmentContext = context
    }
}