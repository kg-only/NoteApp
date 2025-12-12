package com.example.noteapp.repository.alarm

import com.example.noteapp.domain.AlarmModel

interface AlarmScheduler {
    fun schedule(alarmModel: AlarmModel)
    fun cancel(alarmId: Int)
}
