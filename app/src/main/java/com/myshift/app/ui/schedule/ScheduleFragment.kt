package com.myshift.app.ui.schedule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.myshift.app.R
import com.myshift.app.data.api.ApiService
import com.myshift.app.data.repository.ScheduleRepository
import com.myshift.app.network.RetrofitClient
import timber.log.Timber
import java.text.SimpleDateFormat
import java.util.*

class ScheduleFragment : Fragment() {
    
    private lateinit var viewModel: ScheduleViewModel
    private lateinit var adapter: ShiftAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressIndicator: CircularProgressIndicator
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_schedule, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        Timber.d("ScheduleFragment view created")
        
        // Initialize ViewModel
        val apiService = RetrofitClient.retrofit.create(ApiService::class.java)
        val repository = ScheduleRepository(apiService)
        viewModel = ViewModelProvider(
            this,
            ScheduleViewModelFactory(repository)
        )[ScheduleViewModel::class.java]
        
        // Setup RecyclerView
        recyclerView = view.findViewById(R.id.recycler_view_shifts)
        progressIndicator = view.findViewById(R.id.progress_indicator)
        
        adapter = ShiftAdapter()
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
        
        // Observe ViewModel
        observeViewModel()
        
        // Load schedule
        val employeeId = "EMP001" // In a real app, this would come from login
        val weekStart = getCurrentWeekStart()
        viewModel.loadSchedule(employeeId, weekStart)
    }
    
    private fun observeViewModel() {
        viewModel.schedule.observe(viewLifecycleOwner) { schedule ->
            Timber.d("Schedule updated with ${schedule.shifts.size} shifts")
            adapter.submitList(schedule.shifts)
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressIndicator.visibility = if (isLoading) View.VISIBLE else View.GONE
            recyclerView.visibility = if (isLoading) View.GONE else View.VISIBLE
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            Timber.e("Error: $error")
            Toast.makeText(requireContext(), "Error: $error", Toast.LENGTH_LONG).show()
        }
    }
    
    private fun getCurrentWeekStart(): String {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return dateFormat.format(calendar.time)
    }
}
