package com.myshift.app.data.repository

import com.myshift.app.data.Result
import com.myshift.app.data.api.ApiService
import com.myshift.app.data.model.Schedule
import com.myshift.app.data.model.Shift
import com.myshift.app.data.model.ShiftChangeRequest
import com.myshift.app.data.model.ShiftChangeResponse
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*
import retrofit2.Response

class ScheduleRepositoryTest {
    
    private lateinit var apiService: ApiService
    private lateinit var repository: ScheduleRepository
    
    @Before
    fun setup() {
        apiService = mockk()
        repository = ScheduleRepository(apiService)
    }
    
    @Test
    fun `getSchedule returns Success when API call succeeds`() = runTest {
        // Given
        val employeeId = "EMP001"
        val weekStart = "2026-02-10"
        val shifts = listOf(
            Shift("1", employeeId, "John Doe", "2026-02-10", "09:00", "17:00", "Cashier", "Store #1", "scheduled")
        )
        val schedule = Schedule(employeeId, weekStart, "2026-02-16", shifts)
        
        coEvery { apiService.getSchedule(employeeId, weekStart) } returns Response.success(schedule)
        
        // When
        val result = repository.getSchedule(employeeId, weekStart)
        
        // Then
        assertTrue(result is Result.Success)
        assertEquals(schedule, (result as Result.Success).data)
    }
    
    @Test
    fun `getSchedule returns Error when API call fails`() = runTest {
        // Given
        val employeeId = "EMP001"
        val weekStart = "2026-02-10"
        
        coEvery { apiService.getSchedule(employeeId, weekStart) } returns 
            Response.error(404, "Not found".toResponseBody())
        
        // When
        val result = repository.getSchedule(employeeId, weekStart)
        
        // Then
        assertTrue(result is Result.Error)
    }
    
    @Test
    fun `submitShiftChangeRequest returns Success when API call succeeds`() = runTest {
        // Given
        val request = ShiftChangeRequest("1", "EMP001", "Personal emergency", null, null, null, "cover")
        val response = ShiftChangeResponse("REQ001", "pending", "Request submitted successfully")
        
        coEvery { apiService.submitShiftChangeRequest(request) } returns Response.success(response)
        
        // When
        val result = repository.submitShiftChangeRequest(request)
        
        // Then
        assertTrue(result is Result.Success)
        assertEquals(response, (result as Result.Success).data)
    }
    
    @Test
    fun `submitShiftChangeRequest returns Error when API call fails`() = runTest {
        // Given
        val request = ShiftChangeRequest("1", "EMP001", "Personal emergency", null, null, null, "cover")
        
        coEvery { apiService.submitShiftChangeRequest(request) } returns 
            Response.error(400, "Bad request".toResponseBody())
        
        // When
        val result = repository.submitShiftChangeRequest(request)
        
        // Then
        assertTrue(result is Result.Error)
    }
    
    @Test
    fun `getShiftChangeRequests returns Success with list when API call succeeds`() = runTest {
        // Given
        val employeeId = "EMP001"
        val requests = listOf(
            ShiftChangeResponse("REQ001", "pending", "Waiting for approval"),
            ShiftChangeResponse("REQ002", "approved", "Request approved")
        )
        
        coEvery { apiService.getShiftChangeRequests(employeeId) } returns Response.success(requests)
        
        // When
        val result = repository.getShiftChangeRequests(employeeId)
        
        // Then
        assertTrue(result is Result.Success)
        assertEquals(2, (result as Result.Success).data.size)
    }
}
