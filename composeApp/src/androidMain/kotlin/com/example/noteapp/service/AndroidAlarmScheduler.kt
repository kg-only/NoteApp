package com.example.noteapp.service

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresPermission
import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.repository.alarm.AlarmScheduler
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlin.time.ExperimentalTime

class AndroidAlarmScheduler(private val context: Context) : AlarmScheduler {

	private val channelId = "alarm_channel"

	init {
		createNotificationChannel()
	}

	val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

	@OptIn(ExperimentalTime::class)
	@RequiresPermission(Manifest.permission.SCHEDULE_EXACT_ALARM)
	override fun schedule(alarmModel: AlarmModel) {
		alarmModel.dates.forEach { date ->
			val requestCode = alarmModel.id
//			val requestCode = (alarmModel.id * 1000000L + date.toInstant(TimeZone.currentSystemDefault()).epochSeconds).toInt()
			val intent = Intent(context, AlarmReceiver::class.java).apply {
				putExtra("alarm_description", alarmModel.description)
				putExtra("alarm_id", alarmModel.id)
			}
			val pendingIntent = PendingIntent.getBroadcast(
				context,
				requestCode,
				intent,
				PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
			)
			alarmManager.setExactAndAllowWhileIdle(
				AlarmManager.RTC_WAKEUP,
				date.toInstant(TimeZone.currentSystemDefault()).toEpochMilliseconds(),
				pendingIntent
			)
		}
	}

	override fun cancel(alarmId: Int) {
		val intent = Intent(context, AlarmReceiver::class.java)
		val pendingIntent = PendingIntent.getBroadcast(
			context,
			alarmId,
			intent,
			PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
		)
		alarmManager.cancel(pendingIntent)
	}

	private fun createNotificationChannel() {
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
			val name = "Alarm Channel"
			val importance = NotificationManager.IMPORTANCE_HIGH
			val channel = NotificationChannel(channelId, name, importance)
			val notificationManager: NotificationManager =
				context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
			notificationManager.createNotificationChannel(channel)
		}
	}
}