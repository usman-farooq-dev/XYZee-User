package com.xyzee.user.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.R
import com.xyzee.user.activities.ServiceProviderDetailActivity
import com.xyzee.user.databinding.ItemDesignSelectorBinding
import com.xyzee.user.databinding.ItemDesignServiceProviderLayoutBinding

class SelectorAdapter(val context: Context, val list: List<String>) : RecyclerView.Adapter<SelectorAdapter.ViewHolder>() {

    var selectedItem = ""
    class ViewHolder(val binding : ItemDesignSelectorBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignSelectorBinding.inflate(LayoutInflater.from(context), parent, false))
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {
            root.text = list[position]
            if (selectedItem == list[position]){
                root.setBackgroundResource(R.drawable.rounded_edittext_selected)
                root.setTextColor(ContextCompat.getColor(context, R.color.gradient_2))
            }else{
                root.setBackgroundResource(R.drawable.rounded_edittext_2)
                root.setTextColor(ContextCompat.getColor(context, R.color.button_color_2))
            }

            root.setOnClickListener {
                selectedItem = if (selectedItem == list[position]){
                    ""
                }else{
                    list[position]
                }

                notifyDataSetChanged()


            }



        }

    }
}