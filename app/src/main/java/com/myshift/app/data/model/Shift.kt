package com.myshift.app.data.model

import com.google.gson.annotations.SerializedName

data class Shift(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("employee_id")
    val employeeId: String,
    
    @SerializedName("employee_name")
    val employeeName: String,
    
    @SerializedName("date")
    val date: String,
    
    @SerializedName("start_time")
    val startTime: String,
    
    @SerializedName("end_time")
    val endTime: String,
    
    @SerializedName("position")
    val position: String,
    
    @SerializedName("location")
    val location: String,
    
    @SerializedName("status")
    val status: String // "scheduled", "completed", "cancelled"
)
