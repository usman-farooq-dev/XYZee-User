package com.xyzee.user.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import com.xyzee.user.R
import com.xyzee.user.databinding.ActivityDashboardBinding
import com.xyzee.user.fragments.AppointmentFragment
import com.xyzee.user.fragments.CategoryFragment
import com.xyzee.user.fragments.HomeFragment
import com.xyzee.user.fragments.MessagesFragment
import com.xyzee.user.fragments.ProfileFragment
import com.xyzee.user.fragments.ProviderFragment

class DashboardActivity : AppCompatActivity() {

    private val binding : ActivityDashboardBinding by lazy {
        ActivityDashboardBinding.inflate(layoutInflater)
    }

    private var currentFragment: Fragment? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.homeIV.setImageResource(R.drawable.bottom_home_selected)
        loadFragment(HomeFragment())

        setListener()
    }

    private fun setListener() {

        binding.homeIV.setOnClickListener {
            resetViews()
            binding.homeIV.setImageResource(R.drawable.bottom_home_selected)
            loadFragment(HomeFragment())
        }

        binding.providerIV.setOnClickListener {
            resetViews()
            binding.providerIV.setImageResource(R.drawable.bottom_provider_selected)
            loadFragment(ProviderFragment())
        }

        binding.categoryIV.setOnClickListener {
            resetViews()
            binding.categoryIV.setImageResource(R.drawable.bottom_category_selected)
            loadFragment(CategoryFragment())
        }

        binding.appointmentIV.setOnClickListener {
            resetViews()
            binding.appointmentIV.setImageResource(R.drawable.bottom_appointment_selected)
            loadFragment(AppointmentFragment())
        }

        binding.chatIV.setOnClickListener {
            resetViews()
            binding.chatIV.setImageResource(R.drawable.bottom_chat_selected)
            loadFragment(MessagesFragment())
        }

        binding.profileIV.setOnClickListener {
            resetViews()
            binding.profileIV.setImageResource(R.drawable.bottom_profile_selected)
            loadFragment(ProfileFragment())
        }

    }

    private fun resetViews(){
        binding.apply {
            homeIV.setImageResource(R.drawable.bottom_home_non)
            providerIV.setImageResource(R.drawable.bottom_provider_non)
            categoryIV.setImageResource(R.drawable.bottom_category_non)
            appointmentIV.setImageResource(R.drawable.bottom_appointment_non)
            chatIV.setImageResource(R.drawable.bottom_chat_non)
            profileIV.setImageResource(R.drawable.bottom_profile_non)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        val transaction: FragmentTransaction = supportFragmentManager.beginTransaction()
        if (currentFragment != fragment) {
            transaction.setCustomAnimations(R.anim.fade_in, R.anim.fade_out)
            transaction.replace(binding.container.id, fragment)
            transaction.commit()
            currentFragment = fragment
        }
    }
}