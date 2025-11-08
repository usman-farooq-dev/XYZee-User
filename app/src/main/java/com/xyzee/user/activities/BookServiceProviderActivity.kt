package com.xyzee.user.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.flexbox.FlexboxLayoutManager
import com.xyzee.user.R
import com.xyzee.user.adapters.CalendarAdapter
import com.xyzee.user.adapters.SelectorAdapter
import com.xyzee.user.databinding.ActivityBookServiceProviderBinding
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

class BookServiceProviderActivity : AppCompatActivity(), CalendarAdapter.OnItemListener {

    private val binding : ActivityBookServiceProviderBinding by lazy {
        ActivityBookServiceProviderBinding.inflate(layoutInflater)
    }

    private lateinit var selectedDate: LocalDate

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setCalendar()
        setListener()
        setAdapter()
    }

    private fun setAdapter() {
        binding.servicesRV.layoutManager = FlexboxLayoutManager(this)
        binding.servicesRV.adapter = SelectorAdapter(this, arrayListOf("Scalp Massage", "Shampoo & Style", "Beard", "Classic Haircut", "Beard Trim", "Head Shave", "Haircut + Beard Combo"))

        binding.personsRV.layoutManager = FlexboxLayoutManager(this)
        binding.personsRV.adapter = SelectorAdapter(this, arrayListOf("01", "02", "03"))

        binding.slotsRV.layoutManager = GridLayoutManager(this, 3)
        binding.slotsRV.adapter = SelectorAdapter(this, arrayListOf("08:00 AM", "09:00 AM", "10:00 AM", "11:00 AM", "12:00 PM", "01:00 PM", "02:00 PM", "03:00 PM", "04:00 PM"))
    }

    private fun setCalendar() {
        selectedDate = LocalDate.now()
        setMonthView()
    }

    private fun setMonthView() {
        binding.monthYearTV.text = monthYearFromDate(selectedDate)
        val daysInMonth = daysInMonthArray(selectedDate)

        val calendarAdapter = CalendarAdapter(this, daysInMonth, selectedDate, this)
        val layoutManager = GridLayoutManager(this, 7)
        binding.calendarRecyclerView.layoutManager = layoutManager
        binding.calendarRecyclerView.adapter = calendarAdapter
    }

    private fun daysInMonthArray(date: LocalDate): ArrayList<String> {
        val daysInMonthArray = ArrayList<String>()
        val yearMonth = YearMonth.from(date)
        val daysInMonth = yearMonth.lengthOfMonth()
        val firstOfMonth = selectedDate.withDayOfMonth(1)
        val dayOfWeek = firstOfMonth.dayOfWeek.value

        for (i in 1..42) {
            if (i <= dayOfWeek || i > daysInMonth + dayOfWeek) {
                daysInMonthArray.add("")
            } else {
                daysInMonthArray.add((i - dayOfWeek).toString())
            }
        }

        return daysInMonthArray
    }

    private fun monthYearFromDate(date: LocalDate): String {
        val formatter = DateTimeFormatter.ofPattern("MMMM yyyy")
        return date.format(formatter)
    }

    private fun setListener() {
        binding.backIV.setOnClickListener { onBackPressed() }

        binding.prevIV.setOnClickListener {
            selectedDate = selectedDate.minusMonths(1)
            setMonthView()
        }

        binding.nextIV.setOnClickListener {
            selectedDate = selectedDate.plusMonths(1)
            setMonthView()
        }

    }

    override fun onDateClicked(message: String, timestamp: Long) {

    }
}