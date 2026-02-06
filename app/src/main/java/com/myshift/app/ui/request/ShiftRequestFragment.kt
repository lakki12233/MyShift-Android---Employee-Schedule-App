package com.myshift.app.ui.request

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.myshift.app.R
import com.myshift.app.data.api.ApiService
import com.myshift.app.data.model.ShiftChangeRequest
import com.myshift.app.data.repository.ScheduleRepository
import com.myshift.app.network.RetrofitClient
import timber.log.Timber

class ShiftRequestFragment : Fragment() {
    
    private lateinit var viewModel: ShiftRequestViewModel
    private lateinit var progressIndicator: CircularProgressIndicator
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_shift_request, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        Timber.d("ShiftRequestFragment view created")
        
        // Initialize ViewModel
        val apiService = RetrofitClient.retrofit.create(ApiService::class.java)
        val repository = ScheduleRepository(apiService)
        viewModel = ViewModelProvider(
            this,
            ShiftRequestViewModelFactory(repository)
        )[ShiftRequestViewModel::class.java]
        
        progressIndicator = view.findViewById(R.id.progress_indicator)
        val shiftIdInput = view.findViewById<EditText>(R.id.input_shift_id)
        val reasonInput = view.findViewById<EditText>(R.id.input_reason)
        val requestTypeSpinner = view.findViewById<Spinner>(R.id.spinner_request_type)
        val submitButton = view.findViewById<Button>(R.id.button_submit)
        
        submitButton.setOnClickListener {
            val shiftId = shiftIdInput.text.toString()
            val reason = reasonInput.text.toString()
            val requestType = requestTypeSpinner.selectedItem.toString().lowercase()
            
            if (shiftId.isNotEmpty() && reason.isNotEmpty()) {
                val request = ShiftChangeRequest(
                    shiftId = shiftId,
                    employeeId = "EMP001", // In a real app, this would come from login
                    reason = reason,
                    requestType = requestType
                )
                viewModel.submitShiftChangeRequest(request)
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
        
        observeViewModel()
    }
    
    private fun observeViewModel() {
        viewModel.submitResult.observe(viewLifecycleOwner) { response ->
            Timber.i("Request submitted: ${response.requestId}, status: ${response.status}")
            Toast.makeText(
                requireContext(),
                "Request submitted: ${response.message}",
                Toast.LENGTH_LONG
            ).show()
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressIndicator.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            Timber.e("Error: $error")
            Toast.makeText(requireContext(), "Error: $error", Toast.LENGTH_LONG).show()
        }
    }
}
