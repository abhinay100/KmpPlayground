package com.abhinay.kmpplayground

import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter

actual fun formattedNow(): String {
    val formatter = NSDateFormatter()
    formatter.dateFormat = "dd MMM yyyy, HH:mm"
    return formatter.stringFromDate(NSDate())
}