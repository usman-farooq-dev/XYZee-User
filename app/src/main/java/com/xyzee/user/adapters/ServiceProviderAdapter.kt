package com.xyzee.user.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.activities.ServiceProviderDetailActivity
import com.xyzee.user.databinding.ItemDesignServiceProviderLayoutBinding

class ServiceProviderAdapter(val context: Context, val list: List<String>) : RecyclerView.Adapter<ServiceProviderAdapter.ViewHolder>() {

    class ViewHolder(val binding : ItemDesignServiceProviderLayoutBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignServiceProviderLayoutBinding.inflate(LayoutInflater.from(context), parent, false))
    }

    override fun getItemCount(): Int {
        return 10
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {
            root.setOnClickListener {
                context.startActivity(Intent(context, ServiceProviderDetailActivity::class.java))
            }
        }

    }
}