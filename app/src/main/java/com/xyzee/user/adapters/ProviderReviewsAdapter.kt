package com.xyzee.user.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.databinding.ItemDesignProfessionalServiceLayoutBinding
import com.xyzee.user.databinding.ItemDesignReviewLayoutBinding
import com.xyzee.user.databinding.ItemDesignServiceProviderLayoutBinding

class ProviderReviewsAdapter(val context: Context, val list: List<String>) : RecyclerView.Adapter<ProviderReviewsAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignReviewLayoutBinding.inflate(LayoutInflater.from(context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

    }

    override fun getItemCount(): Int {
        return 5
    }

    class ViewHolder(val binding : ItemDesignReviewLayoutBinding): RecyclerView.ViewHolder(binding.root)


}