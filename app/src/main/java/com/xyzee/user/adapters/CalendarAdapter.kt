package com.xyzee.user.adapters

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.os.Build
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.xyzee.user.R
import com.xyzee.user.databinding.CalendarCellBinding
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import kotlin.collections.ArrayList

@RequiresApi(Build.VERSION_CODES.O)
class CalendarAdapter(
    private val context: Context,
    private val daysOfMonth: ArrayList<String>,
    private val selectedDate: LocalDate,
    private val onItemListener: OnItemListener
) : RecyclerView.Adapter<CalendarAdapter.ViewHolder>(){

    interface OnItemListener {
        fun onDateClicked(message: String, timestamp: Long)
    }

    private var selectedPosition = -1

    init {
        // Initialize the selected position to the index of the current selected date
        val dayOfMonth = selectedDate.dayOfMonth.toString()
        selectedPosition = daysOfMonth.indexOf(dayOfMonth)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(CalendarCellBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {
        holder.binding.cellDayText.text = daysOfMonth[position]

        // Highlight the selected date
        if (position == selectedPosition) {
            holder.binding.cellDayText.setBackgroundResource(R.drawable.rounded_selector)
            holder.binding.cellDayText.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.white))

        } else {
            holder.binding.cellDayText.setBackgroundResource(0)
            holder.binding.cellDayText.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.black))
        }

        holder.itemView.setOnClickListener {

            if (daysOfMonth[position] != null && daysOfMonth[position] != "") {

                val selectedDateString = "${daysOfMonth[position]}/${selectedDate.monthValue}/${selectedDate.year}"
                val formatter = DateTimeFormatter.ofPattern("d/M/yyyy")
                val selectedLocalDate = LocalDate.parse(selectedDateString, formatter)

                val selectedYear = selectedDate.year
                val selectedMonth = selectedDate.monthValue
                val dateTimeInMillis = dateToMillis(daysOfMonth[position].toInt(), selectedMonth, selectedYear)

                val previousPosition = selectedPosition
                selectedPosition = position

                val timestamp = selectedLocalDate.atStartOfDay(ZoneOffset.UTC).toEpochSecond() * 1000
                onItemListener.onDateClicked(selectedDateString, timestamp)

                notifyItemChanged(previousPosition)
                notifyItemChanged(selectedPosition)
            }
        }
    }

    override fun getItemCount(): Int {
        return daysOfMonth.size
    }

    inner class ViewHolder(val binding : CalendarCellBinding) : RecyclerView.ViewHolder(binding.root)

    private fun dateToMillis(day: Int, month: Int, year: Int): Long {
        val localDate = LocalDate.of(year, month, day)
        return localDate.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    }

}
