package com.myshift.app.ui.request

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myshift.app.data.Result
import com.myshift.app.data.model.ShiftChangeRequest
import com.myshift.app.data.model.ShiftChangeResponse
import com.myshift.app.data.repository.ScheduleRepository
import kotlinx.coroutines.launch
import timber.log.Timber

class ShiftRequestViewModel(private val repository: ScheduleRepository) : ViewModel() {
    
    private val _submitResult = MutableLiveData<ShiftChangeResponse>()
    val submitResult: LiveData<ShiftChangeResponse> = _submitResult
    
    private val _requests = MutableLiveData<List<ShiftChangeResponse>>()
    val requests: LiveData<List<ShiftChangeResponse>> = _requests
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error
    
    fun submitShiftChangeRequest(request: ShiftChangeRequest) {
        viewModelScope.launch {
            _isLoading.value = true
            Timber.d("Submitting shift change request for shift: ${request.shiftId}")
            
            when (val result = repository.submitShiftChangeRequest(request)) {
                is Result.Success -> {
                    _submitResult.value = result.data
                    _isLoading.value = false
                    Timber.i("Shift change request submitted successfully: ${result.data.requestId}")
                }
                is Result.Error -> {
                    _error.value = result.message
                    _isLoading.value = false
                    Timber.e("Failed to submit request: ${result.message}")
                }
                is Result.Loading -> {
                    // Already handled
                }
            }
        }
    }
    
    fun loadShiftChangeRequests(employeeId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            Timber.d("Loading shift change requests for employee: $employeeId")
            
            when (val result = repository.getShiftChangeRequests(employeeId)) {
                is Result.Success -> {
                    _requests.value = result.data
                    _isLoading.value = false
                    Timber.i("Loaded ${result.data.size} shift change requests")
                }
                is Result.Error -> {
                    _error.value = result.message
                    _isLoading.value = false
                    Timber.e("Failed to load requests: ${result.message}")
                }
                is Result.Loading -> {
                    // Already handled
                }
            }
        }
    }
}
