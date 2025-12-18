package com.example.noteapp.service

import android.Manifest
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.annotation.RequiresPermission
import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.repository.alarm.AlarmRepository
import com.example.noteapp.repository.alarm.AlarmScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import org.koin.java.KoinJavaComponent.inject
import kotlin.time.ExperimentalTime

class AndroidAlarmScheduler(private val context: Context) : AlarmScheduler {

	val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

	@OptIn(ExperimentalTime::class)
	@RequiresPermission(Manifest.permission.SCHEDULE_EXACT_ALARM)
	override fun schedule(alarmModel: AlarmModel) {
		val repository: AlarmRepository = inject<AlarmRepository>(AlarmRepository::class.java).value
		val scheduler = inject<AlarmScheduler>(AlarmScheduler::class.java).value
		println("### schedule $alarmModel")

		val dateToSchedule = alarmModel.dates.firstOrNull()  ?: return



		val requestCode = alarmModel.id
		val dateInMillis =
			dateToSchedule.toInstant(TimeZone.currentSystemDefault()).toEpochMilliseconds()
		val intent = Intent(context, AlarmReceiver::class.java).apply {
			putExtra("alarm_description", alarmModel.description)
			putExtra("alarm_id", requestCode)
			putExtra("alarm_date_millis", dateInMillis)
		}
		val pendingIntent = PendingIntent.getBroadcast(
			context,
			requestCode,
			intent,
			PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
		)
		alarmManager.setExactAndAllowWhileIdle(
			AlarmManager.RTC_WAKEUP,
			dateInMillis,
			pendingIntent
		)
	}

	override fun cancel(alarmId: Int) {
		println("### cancel $alarmId")
		val intent = Intent(context, AlarmReceiver::class.java)
		val pendingIntent = PendingIntent.getBroadcast(
			context,
			alarmId,
			intent,
			PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
		)
		alarmManager.cancel(pendingIntent)
	}
}