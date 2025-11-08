package com.xyzee.user.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserModel(
    var id: String = "",
    val username: String = "",
    var fullName: String = "",
    var email: String = "",
    var password: String = "",
    var phoneNumber: String = "",
    var token: String = "",
    var image: String = "",
    var userDate: Long = 0L,
    var userRole: String = "",
    var deviceType: String = "",
    var loginMethod: String = "",
    var isOnline: Boolean = false,
) : Parcelable
