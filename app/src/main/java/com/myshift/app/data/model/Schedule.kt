package com.myshift.app.data.model

import com.google.gson.annotations.SerializedName

data class Schedule(
    @SerializedName("employee_id")
    val employeeId: String,
    
    @SerializedName("week_start")
    val weekStart: String,
    
    @SerializedName("week_end")
    val weekEnd: String,
    
    @SerializedName("shifts")
    val shifts: List<Shift>
)
