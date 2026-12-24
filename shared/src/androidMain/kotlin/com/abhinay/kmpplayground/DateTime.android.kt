package com.abhinay.kmpplayground

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

actual fun formattedNow(): String =
    SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date())
