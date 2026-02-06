package com.myshift.app.data.api

import com.myshift.app.data.model.Schedule
import com.myshift.app.data.model.ShiftChangeRequest
import com.myshift.app.data.model.ShiftChangeResponse
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    @GET("schedules/{employeeId}")
    suspend fun getSchedule(
        @Path("employeeId") employeeId: String,
        @Query("week_start") weekStart: String
    ): Response<Schedule>
    
    @POST("shift-requests")
    suspend fun submitShiftChangeRequest(
        @Body request: ShiftChangeRequest
    ): Response<ShiftChangeResponse>
    
    @GET("shift-requests/{employeeId}")
    suspend fun getShiftChangeRequests(
        @Path("employeeId") employeeId: String
    ): Response<List<ShiftChangeResponse>>
}
