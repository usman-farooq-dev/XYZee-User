package com.xyzee.user.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.databinding.ItemDesignConversationLayoutBinding
import java.util.Calendar
import kotlin.apply
import kotlin.collections.ArrayList

class ConversationAdapter(val context: Context, private val list: ArrayList<String>) :
    RecyclerView.Adapter<ConversationAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignConversationLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount(): Int {
       return 3
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {
            if (position == 1) {
                myLayout.root.visibility = View.VISIBLE
                reciverLayout.root.visibility = View.GONE
            }else {
                myLayout.root.visibility = View.GONE
                reciverLayout.root.visibility = View.VISIBLE
            }
        }
    }

    inner class ViewHolder(val binding : ItemDesignConversationLayoutBinding) : RecyclerView.ViewHolder(binding.root)

}
