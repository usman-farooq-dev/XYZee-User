package com.xyzee.user.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.xyzee.user.R
import com.xyzee.user.activities.NotificationActivity
import com.xyzee.user.adapters.CategoryAdapter
import com.xyzee.user.adapters.ChatAdapter
import com.xyzee.user.databinding.FragmentMessagesBinding

class MessagesFragment : Fragment() {

    private val binding : FragmentMessagesBinding by lazy {
        FragmentMessagesBinding.inflate(layoutInflater)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {

        setListener()
        setAdapter()

        return binding.root
    }

    private fun setListener() {
        binding.notificationIV.setOnClickListener {
            startActivity(Intent(fragmentContext, NotificationActivity::class.java))
        }
    }

    private fun setAdapter() {
        binding.chatRV.layoutManager = LinearLayoutManager(fragmentContext)
        binding.chatRV.adapter = ChatAdapter(fragmentContext, arrayListOf())
    }

    lateinit var fragmentContext : Context
    override fun onAttach(context: Context) {
        super.onAttach(context)
        fragmentContext = context
    }
}