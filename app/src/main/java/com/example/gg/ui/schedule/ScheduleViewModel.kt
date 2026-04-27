package com.example.gg.ui.schedule

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.gg.data.mock.MockData
import com.example.gg.domain.model.ScheduleEntry

class ScheduleViewModel : ViewModel() {

    private val _schedule = MutableLiveData<List<ScheduleEntry>>()
    val schedule: LiveData<List<ScheduleEntry>> = _schedule

    fun loadSchedule() {
        _schedule.value = MockData.schedule
    }
}
