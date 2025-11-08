package com.xyzee.user.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.activities.CategoryDetailActivity
import com.xyzee.user.activities.ConversationActivity
import com.xyzee.user.activities.ServiceProviderDetailActivity
import com.xyzee.user.databinding.ItemDesignCategoryLayoutBinding
import com.xyzee.user.databinding.ItemDesignChatsLayoutBinding
import com.xyzee.user.databinding.ItemDesignServiceProviderLayoutBinding

class ChatAdapter(val context: Context, val list: List<String>) : RecyclerView.Adapter<ChatAdapter.ViewHolder>() {

    class ViewHolder(val binding : ItemDesignChatsLayoutBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignChatsLayoutBinding.inflate(LayoutInflater.from(context), parent, false))
    }

    override fun getItemCount(): Int {
        return 10
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {
            root.setOnClickListener {
                context.startActivity(Intent(context, ConversationActivity::class.java))
            }
        }

    }
}