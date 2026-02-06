package com.myshift.app.ui.schedule

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.myshift.app.R
import com.myshift.app.data.model.Shift

class ShiftAdapter : ListAdapter<Shift, ShiftAdapter.ShiftViewHolder>(ShiftDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShiftViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_shift, parent, false)
        return ShiftViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ShiftViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    class ShiftViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val dateText: TextView = itemView.findViewById(R.id.text_date)
        private val timeText: TextView = itemView.findViewById(R.id.text_time)
        private val positionText: TextView = itemView.findViewById(R.id.text_position)
        private val locationText: TextView = itemView.findViewById(R.id.text_location)
        private val statusText: TextView = itemView.findViewById(R.id.text_status)
        
        fun bind(shift: Shift) {
            dateText.text = shift.date
            timeText.text = "${shift.startTime} - ${shift.endTime}"
            positionText.text = shift.position
            locationText.text = shift.location
            statusText.text = shift.status.uppercase()
        }
    }
    
    private class ShiftDiffCallback : DiffUtil.ItemCallback<Shift>() {
        override fun areItemsTheSame(oldItem: Shift, newItem: Shift): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: Shift, newItem: Shift): Boolean {
            return oldItem == newItem
        }
    }
}
