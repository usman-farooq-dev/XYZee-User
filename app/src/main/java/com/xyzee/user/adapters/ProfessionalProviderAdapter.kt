package com.xyzee.user.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.activities.ProfessionalDetailActivity
import com.xyzee.user.databinding.ItemDesignProfessionalServiceLayoutBinding
import com.xyzee.user.databinding.ItemDesignServiceProviderLayoutBinding

class ProfessionalProviderAdapter(val context: Context, val list: List<String>) : RecyclerView.Adapter<ProfessionalProviderAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignProfessionalServiceLayoutBinding.inflate(LayoutInflater.from(context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.root.setOnClickListener {
            context.startActivity(Intent(context, ProfessionalDetailActivity::class.java))
        }

    }

    override fun getItemCount(): Int {
        return 10
    }

    class ViewHolder(val binding : ItemDesignProfessionalServiceLayoutBinding): RecyclerView.ViewHolder(binding.root)


}