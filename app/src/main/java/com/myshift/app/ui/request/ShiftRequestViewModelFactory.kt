package com.myshift.app.ui.request

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.myshift.app.data.repository.ScheduleRepository

class ShiftRequestViewModelFactory(
    private val repository: ScheduleRepository
) : ViewModelProvider.Factory {
    
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ShiftRequestViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ShiftRequestViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
