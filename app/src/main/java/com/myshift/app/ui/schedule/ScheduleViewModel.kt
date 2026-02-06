package com.myshift.app.ui.schedule

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myshift.app.data.Result
import com.myshift.app.data.model.Schedule
import com.myshift.app.data.repository.ScheduleRepository
import kotlinx.coroutines.launch
import timber.log.Timber

class ScheduleViewModel(private val repository: ScheduleRepository) : ViewModel() {
    
    private val _schedule = MutableLiveData<Schedule>()
    val schedule: LiveData<Schedule> = _schedule
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    fun loadSchedule(employeeId: String, weekStart: String) {
        viewModelScope.launch {
            _isLoading.value = true
            Timber.d("Loading schedule for employee: $employeeId")
            
            when (val result = repository.getSchedule(employeeId, weekStart)) {
                is Result.Success -> {
                    _schedule.value = result.data
                    _isLoading.value = false
                    Timber.i("Schedule loaded successfully with ${result.data.shifts.size} shifts")
                }
                is Result.Error -> {
                    _error.value = result.message
                    _isLoading.value = false
                    Timber.e("Failed to load schedule: ${result.message}")
                }
                is Result.Loading -> {
                    // Already handled
                }
            }
        }
    }
    
    fun refreshSchedule(employeeId: String, weekStart: String) {
        Timber.d("Refreshing schedule")
        loadSchedule(employeeId, weekStart)
    }
}
