package com.xyzee.user.fragments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.xyzee.user.R
import com.xyzee.user.activities.NotificationActivity
import com.xyzee.user.adapters.ProfessionalProviderAdapter
import com.xyzee.user.adapters.ServiceProviderAdapter
import com.xyzee.user.databinding.FragmentProfileBinding
import com.xyzee.user.databinding.FragmentProviderBinding

class ProviderFragment : Fragment() {

    private val binding : FragmentProviderBinding by lazy {
        FragmentProviderBinding.inflate(layoutInflater)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?): View {

        setProfessionalAdapter()
        setListener()

        return binding.root
     }

    private fun setListener() {
        binding.apply {
            tab1.setOnClickListener {
                tab1.setBackgroundResource(R.drawable.rounded_selector)
                tab1.setTextColor(ContextCompat.getColor(fragmentContext, R.color.white))

                tab2.setBackgroundResource(0)
                tab2.setTextColor(ContextCompat.getColor(fragmentContext, R.color.black))

                setProfessionalAdapter()
            }

            tab2.setOnClickListener {
                tab2.setBackgroundResource(R.drawable.rounded_selector)
                tab2.setTextColor(ContextCompat.getColor(fragmentContext, R.color.white))

                tab1.setBackgroundResource(0)
                tab1.setTextColor(ContextCompat.getColor(fragmentContext, R.color.black))

                setServiceProviderAdapter()
            }

            notificationIV.setOnClickListener {
                startActivity(Intent(fragmentContext, NotificationActivity::class.java))
            }
        }
    }

    private fun setProfessionalAdapter() {
        binding.providerRV.layoutManager = LinearLayoutManager(fragmentContext)
        binding.providerRV.adapter = ProfessionalProviderAdapter(fragmentContext, arrayListOf())
    }

    private fun setServiceProviderAdapter() {
        binding.providerRV.layoutManager = LinearLayoutManager(fragmentContext)
        binding.providerRV.adapter = ServiceProviderAdapter(fragmentContext, arrayListOf())
    }

    lateinit var fragmentContext : Context
    override fun onAttach(context: Context) {
        super.onAttach(context)
        fragmentContext = context
    }

}