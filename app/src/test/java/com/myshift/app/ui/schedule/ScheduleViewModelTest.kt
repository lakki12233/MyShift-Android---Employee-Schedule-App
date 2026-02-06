package com.myshift.app.ui.schedule

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.myshift.app.data.Result
import com.myshift.app.data.model.Schedule
import com.myshift.app.data.model.Shift
import com.myshift.app.data.repository.ScheduleRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*

@ExperimentalCoroutinesApi
class ScheduleViewModelTest {
    
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()
    
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: ScheduleRepository
    private lateinit var viewModel: ScheduleViewModel
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = ScheduleViewModel(repository)
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `loadSchedule should update schedule LiveData on success`() = runTest {
        // Given
        val employeeId = "EMP001"
        val weekStart = "2026-02-10"
        val shifts = listOf(
            Shift("1", employeeId, "John Doe", "2026-02-10", "09:00", "17:00", "Cashier", "Store #1", "scheduled")
        )
        val schedule = Schedule(employeeId, weekStart, "2026-02-16", shifts)
        
        coEvery { repository.getSchedule(employeeId, weekStart) } returns Result.Success(schedule)
        
        // When
        viewModel.loadSchedule(employeeId, weekStart)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        assertEquals(schedule, viewModel.schedule.value)
        assertEquals(false, viewModel.isLoading.value)
    }
    
    @Test
    fun `loadSchedule should update error LiveData on failure`() = runTest {
        // Given
        val employeeId = "EMP001"
        val weekStart = "2026-02-10"
        val errorMessage = "Network error"
        
        coEvery { repository.getSchedule(employeeId, weekStart) } returns 
            Result.Error(Exception(errorMessage), errorMessage)
        
        // When
        viewModel.loadSchedule(employeeId, weekStart)
        testDispatcher.scheduler.advanceUntilIdle()
        
        // Then
        assertEquals(errorMessage, viewModel.error.value)
        assertEquals(false, viewModel.isLoading.value)
    }
    
    @Test
    fun `loadSchedule should set isLoading to true initially`() = runTest {
        // Given
        val employeeId = "EMP001"
        val weekStart = "2026-02-10"
        val schedule = Schedule(employeeId, weekStart, "2026-02-16", emptyList())
        
        coEvery { repository.getSchedule(employeeId, weekStart) } returns Result.Success(schedule)
        
        // When
        viewModel.loadSchedule(employeeId, weekStart)
        
        // Then (before advancing dispatcher)
        assertEquals(true, viewModel.isLoading.value)
    }
}
