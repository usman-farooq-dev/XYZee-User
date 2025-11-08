package com.xyzee.user.fragments

import android.app.AlertDialog
import android.app.ProgressDialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.*

open class BaseFragment : Fragment() {

    //protected lateinit var mAuth: FirebaseAuth
    //protected lateinit var db: FirebaseFirestore
    protected lateinit var mDialog: ProgressDialog

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ✅ Initialize Firebase once per fragment (safe check)
        //FirebaseApp.initializeApp(requireContext())
        //mAuth = FirebaseAuth.getInstance()
        //db = FirebaseFirestore.getInstance()

        // ✅ Setup Progress Dialog
        mDialog = ProgressDialog(requireContext()).apply {
            setMessage("Please wait...")
            setCancelable(false)
        }
    }

    // ✅ Common Toast
    fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    // ✅ Common Alert Dialog
    fun showAlert(message: String) {
        val builder = AlertDialog.Builder(requireContext())
            .setTitle("Alert")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }

        builder.show()
    }

    // ✅ Common Material Date Picker
    fun showMaterialDatePicker(
        title: String = "Select Date",
        onDateSelected: (timestamp: Long, formattedDate: String) -> Unit
    ) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText(title)
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
            .build()

        datePicker.addOnPositiveButtonClickListener { selection ->
            val formattedDate = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())
                .format(Date(selection))
            onDateSelected(selection, formattedDate)
        }

        datePicker.show(parentFragmentManager, "date_picker")
    }
}
