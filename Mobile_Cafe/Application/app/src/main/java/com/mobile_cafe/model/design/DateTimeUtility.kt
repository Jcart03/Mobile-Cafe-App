package com.mobile_cafe.model.design

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateTimeUtility {

    fun getFormattedDate(): String {
        val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val currentDate = Date()
        return dateFormatter.format(currentDate)
    }
    fun getFormattedTime(): String {
        val timeFormatter = SimpleDateFormat("HH-mm-ss", Locale.getDefault())
        val currentTime = Date()
        return timeFormatter.format(currentTime)
    }
}