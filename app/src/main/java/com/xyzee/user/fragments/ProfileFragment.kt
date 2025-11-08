package com.xyzee.user.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.xyzee.user.R
import com.xyzee.user.activities.MyAccountActivity
import com.xyzee.user.activities.NotificationActivity
import com.xyzee.user.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private val binding : FragmentProfileBinding by lazy {
        FragmentProfileBinding.inflate(layoutInflater)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View {

        setListener()

        return binding.root
    }

    private fun setListener() {

        binding.apply {
            editIV.setOnClickListener {
                startActivity(Intent(fragmentContext, MyAccountActivity::class.java))
            }

            accountLL.setOnClickListener {
                startActivity(Intent(fragmentContext, MyAccountActivity::class.java))
            }

            notificationLL.setOnClickListener {
                startActivity(Intent(fragmentContext, NotificationActivity::class.java))
            }
        }

    }


    lateinit var fragmentContext: Context
    override fun onAttach(context: Context) {
        super.onAttach(context)
        fragmentContext = context
    }

}