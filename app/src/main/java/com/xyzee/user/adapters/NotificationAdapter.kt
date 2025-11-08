package com.xyzee.user.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.databinding.ItemDesignNotificationLayoutBinding
import kotlin.apply
import kotlin.collections.ArrayList
import kotlin.jvm.java

class NotificationAdapter(val context: Context, val list: ArrayList<String>) :
    RecyclerView.Adapter<NotificationAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignNotificationLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount() = 9

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {

            root.setOnClickListener {
                //context.startActivity(Intent(context, ConversationActivity::class.java))
            }
        }
    }

    class ViewHolder(val binding : ItemDesignNotificationLayoutBinding) : RecyclerView.ViewHolder(binding.root)

}
