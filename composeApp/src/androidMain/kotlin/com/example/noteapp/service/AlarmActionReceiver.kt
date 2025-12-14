package com.example.noteapp.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationManagerCompat
import com.example.noteapp.database.AlarmsDao
import com.example.noteapp.repository.alarm.AlarmRepository
import com.example.noteapp.repository.alarm.AlarmScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.koin.java.KoinJavaComponent.inject
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

class AlarmActionReceiver : BroadcastReceiver() {
	@OptIn(ExperimentalTime::class)
	override fun onReceive(context: Context, intent: Intent?) {
		val alarmDateMillis = intent?.getLongExtra("alarm_date_millis", -1) ?: return
		val alarmId = intent.getIntExtra("alarm_id", -1)
		val repository = inject<AlarmRepository>(AlarmRepository::class.java).value
		val scheduler = inject<AlarmScheduler>(AlarmScheduler::class.java).value
		CoroutineScope(Dispatchers.IO).launch {
			val alarm = repository.getAlarmById(alarmId) ?: return@launch
			val dateTime = Instant
				.fromEpochMilliseconds(alarmDateMillis)
				.toLocalDateTime(TimeZone.currentSystemDefault())

			when (intent.action) {
				"ACTION_SNOOZE" -> {
					val newDates = alarm.dates.toMutableSet().apply {
						this.find { it == dateTime }?.second?.plus(10)
					}
					val newAlarm = alarm.copy(dates = newDates)
					repository.replaceAlarm(newAlarm)
					scheduler.schedule(newAlarm)
				}

				"ACTION_DISMISS" -> {
					val newDates = alarm.dates.toMutableSet().apply {
						this.remove(dateTime)
					}
					val isHasDates = newDates.isNotEmpty()
					repository.replaceAlarm(alarm.copy(isActive = isHasDates))
				}
			}

			// удаляем уведомление
			NotificationManagerCompat.from(context).cancel(alarmId)
		}
	}
}
