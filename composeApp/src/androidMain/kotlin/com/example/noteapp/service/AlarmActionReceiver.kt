package com.example.noteapp.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationManagerCompat
import com.example.noteapp.database.AlarmsDao
import com.example.noteapp.repository.alarm.AlarmScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDateTime
import org.koin.java.KoinJavaComponent.inject
import kotlin.time.ExperimentalTime

class AlarmActionReceiver : BroadcastReceiver() {
	@OptIn(ExperimentalTime::class)
	override fun onReceive(context: Context, intent: Intent?) {
		val alarmId = intent?.getIntExtra("alarm_id", -1) ?: return
		val scheduler: AlarmScheduler by inject(AlarmScheduler::class.java)
		val dao: AlarmsDao by inject(AlarmsDao::class.java)
		CoroutineScope(Dispatchers.IO).launch {
			when (intent.action) {
				"ACTION_SNOOZE" -> {
					val alarm = dao.getById(alarmId)
					val newDate = LocalDateTime(
						hour = alarm.date.hour,
						month = alarm.date.month,
						minute = alarm.date.minute,
						year = alarm.date.year,
						day = alarm.date.day,
						second = alarm.date.second + 10,
						nanosecond = alarm.date.nanosecond,
					)
					scheduler.schedule(alarm.copy(date = newDate))
				}
				
				"ACTION_DISMISS" -> {
					// отменяем — ничего не делаем или удаляем из репозитория
				}
			}
			
			// удаляем уведомление
			NotificationManagerCompat.from(context).cancel(alarmId)
		}
	}
}
