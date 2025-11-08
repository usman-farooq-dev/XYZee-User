package com.xyzee.user.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.activities.CompleteScheduleActivity
import com.xyzee.user.activities.NewScheduleActivity
import com.xyzee.user.activities.ProfessionalDetailActivity
import com.xyzee.user.databinding.ItemDesignAppointmentLayoutBinding
import com.xyzee.user.databinding.ItemDesignProfessionalServiceLayoutBinding
import com.xyzee.user.databinding.ItemDesignServiceProviderLayoutBinding

class ScheduleServiceAdapter(val context: Context, val list: List<String>, val type: String) : RecyclerView.Adapter<ScheduleServiceAdapter.ViewHolder>() {

    class ViewHolder(val binding : ItemDesignAppointmentLayoutBinding): RecyclerView.ViewHolder(binding.root)

    override fun getItemCount(): Int {
        return 10
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemDesignAppointmentLayoutBinding.inflate(LayoutInflater.from(context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.statusTV.text = type

        holder.binding.root.setOnClickListener {
            if (type == "Completed"){
                context.startActivity(Intent(context, CompleteScheduleActivity::class.java))
            }else{
                context.startActivity(Intent(context, NewScheduleActivity::class.java))
            }
        }

    }



}