package com.xyzee.user.activities

import android.app.AlertDialog
import android.app.ProgressDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.*

open class BaseActivity : AppCompatActivity() {

    //lateinit var mAuth: FirebaseAuth
    //lateinit var db: FirebaseFirestore
    lateinit var mDialog: ProgressDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Initialize Firebase once for all activities
        //FirebaseApp.initializeApp(this)
        //db = FirebaseFirestore.getInstance()
        //mAuth = FirebaseAuth.getInstance()

        // ✅ Common Progress Dialog
        mDialog = ProgressDialog(this)
        mDialog.setMessage("Please wait...")
        mDialog.setCancelable(false)
    }

    // ✅ Common Toast Helper
    fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    // ✅ Common Alert Dialog Helper
    fun showAlert(message: String) {
        val builder = AlertDialog.Builder(this)
            .setTitle("Alert")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }

        builder.show()
    }

    // ✅ Common Material Date Picker Helper
    fun showMaterialDatePicker(
        title: String = "Select Date",
        onDateSelected: (timestamp: Long, formattedDate: String) -> Unit
    ) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText(title)
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
            .build()

        datePicker.addOnPositiveButtonClickListener { selection ->
            val formattedDate =
                SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()).format(Date(selection))
            onDateSelected(selection, formattedDate)
        }

        datePicker.show(supportFragmentManager, "date_picker")
    }
}
