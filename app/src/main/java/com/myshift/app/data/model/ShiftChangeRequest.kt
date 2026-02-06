package com.myshift.app.data.model

import com.google.gson.annotations.SerializedName

data class ShiftChangeRequest(
    @SerializedName("shift_id")
    val shiftId: String,
    
    @SerializedName("employee_id")
    val employeeId: String,
    
    @SerializedName("reason")
    val reason: String,
    
    @SerializedName("new_date")
    val newDate: String? = null,
    
    @SerializedName("new_start_time")
    val newStartTime: String? = null,
    
    @SerializedName("new_end_time")
    val newEndTime: String? = null,
    
    @SerializedName("request_type")
    val requestType: String // "swap", "cover", "time_change"
)

data class ShiftChangeResponse(
    @SerializedName("request_id")
    val requestId: String,
    
    @SerializedName("status")
    val status: String, // "pending", "approved", "denied"
    
    @SerializedName("message")
    val message: String
)
