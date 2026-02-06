package com.myshift.app.data.repository

import com.myshift.app.data.Result
import com.myshift.app.data.api.ApiService
import com.myshift.app.data.model.Schedule
import com.myshift.app.data.model.ShiftChangeRequest
import com.myshift.app.data.model.ShiftChangeResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.lang.Exception

class ScheduleRepository(private val apiService: ApiService) {
    
    suspend fun getSchedule(employeeId: String, weekStart: String): Result<Schedule> {
        return withContext(Dispatchers.IO) {
            try {
                Timber.d("Fetching schedule for employee: $employeeId, week: $weekStart")
                val startTime = System.currentTimeMillis()
                
                val response = apiService.getSchedule(employeeId, weekStart)
                
                val duration = System.currentTimeMillis() - startTime
                Timber.d("API call completed in ${duration}ms")
                
                if (response.isSuccessful && response.body() != null) {
                    Timber.i("Successfully fetched schedule with ${response.body()!!.shifts.size} shifts")
                    Result.Success(response.body()!!)
                } else {
                    val errorMsg = "Failed to fetch schedule: ${response.code()} - ${response.message()}"
                    Timber.e(errorMsg)
                    Result.Error(Exception(errorMsg), errorMsg)
                }
            } catch (e: Exception) {
                Timber.e(e, "Error fetching schedule")
                Result.Error(e, e.message ?: "Unknown error occurred")
            }
        }
    }
    
    suspend fun submitShiftChangeRequest(request: ShiftChangeRequest): Result<ShiftChangeResponse> {
        return withContext(Dispatchers.IO) {
            try {
                Timber.d("Submitting shift change request for shift: ${request.shiftId}")
                val startTime = System.currentTimeMillis()
                
                val response = apiService.submitShiftChangeRequest(request)
                
                val duration = System.currentTimeMillis() - startTime
                Timber.d("API call completed in ${duration}ms")
                
                if (response.isSuccessful && response.body() != null) {
                    Timber.i("Successfully submitted shift change request: ${response.body()!!.requestId}")
                    Result.Success(response.body()!!)
                } else {
                    val errorMsg = "Failed to submit request: ${response.code()} - ${response.message()}"
                    Timber.e(errorMsg)
                    Result.Error(Exception(errorMsg), errorMsg)
                }
            } catch (e: Exception) {
                Timber.e(e, "Error submitting shift change request")
                Result.Error(e, e.message ?: "Unknown error occurred")
            }
        }
    }
    
    suspend fun getShiftChangeRequests(employeeId: String): Result<List<ShiftChangeResponse>> {
        return withContext(Dispatchers.IO) {
            try {
                Timber.d("Fetching shift change requests for employee: $employeeId")
                val startTime = System.currentTimeMillis()
                
                val response = apiService.getShiftChangeRequests(employeeId)
                
                val duration = System.currentTimeMillis() - startTime
                Timber.d("API call completed in ${duration}ms")
                
                if (response.isSuccessful && response.body() != null) {
                    Timber.i("Successfully fetched ${response.body()!!.size} shift change requests")
                    Result.Success(response.body()!!)
                } else {
                    val errorMsg = "Failed to fetch requests: ${response.code()} - ${response.message()}"
                    Timber.e(errorMsg)
                    Result.Error(Exception(errorMsg), errorMsg)
                }
            } catch (e: Exception) {
                Timber.e(e, "Error fetching shift change requests")
                Result.Error(e, e.message ?: "Unknown error occurred")
            }
        }
    }
}
