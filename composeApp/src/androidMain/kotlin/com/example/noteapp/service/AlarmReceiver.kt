package com.example.noteapp.service

import android.Manifest
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.PowerManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class AlarmReceiver : BroadcastReceiver() {
	
	@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
	override fun onReceive(context: Context, intent: Intent?) {
		val alarmId = intent?.getIntExtra("alarm_id", -1) ?: return
		
		showCountdownNotification(context, alarmId)
		triggerVibration(context)
		playAlarmSound(context)
		wakeScreen(context)
	}
	
	private fun triggerVibration(context: Context) {
		val totalDurationMs = 3000L
		val vibrateMs = 500L
		val pauseMs = 500L
		
		// Build the pattern dynamically
		val pattern = mutableListOf<Long>()
		pattern.add(0L) // initial delay
		var elapsed = 0L
		while (elapsed < totalDurationMs) {
			pattern.add(vibrateMs)
			elapsed += vibrateMs
			if (elapsed >= totalDurationMs) break
			pattern.add(pauseMs)
			elapsed += pauseMs
		}
		
		val repeatIndex = -1 // do not repeat infinitely
		
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
			val vibratorManager =
				context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
			val defaultVibrator = vibratorManager.defaultVibrator
			defaultVibrator.vibrate(
				VibrationEffect.createWaveform(
					pattern.toLongArray(),
					repeatIndex
				)
			)
		} else {
			val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
			if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
				vibrator.vibrate(VibrationEffect.createWaveform(pattern.toLongArray(), repeatIndex))
			} else {
				@Suppress("DEPRECATION")
				vibrator.vibrate(pattern.toLongArray(), repeatIndex)
			}
		}
	}
	
	
	private fun playAlarmSound(context: Context) {
		val alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
			?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
		val ringtone = RingtoneManager.getRingtone(context, alarmUri)
		ringtone?.play()
		
		// Stop after 3 seconds
		Handler(Looper.getMainLooper()).postDelayed({
			ringtone?.stop()
		}, 3000)
	}
	
	private fun wakeScreen(context: Context) {
		val powerManager = context.getSystemService(Context.POWER_SERVICE) as PowerManager
		val wakeLock = powerManager.newWakeLock(
			PowerManager.SCREEN_BRIGHT_WAKE_LOCK or PowerManager.ACQUIRE_CAUSES_WAKEUP,
			"NoteApp:AlarmWakeLock"
		)
		wakeLock.acquire(3000) // Wake for 3 seconds
		// Automatically releases after 3 seconds
	}
	
	@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
	private fun showCountdownNotification(context: Context, alarmId: Int) {
		val channelId = "alarm_channel"
		val notificationManager = NotificationManagerCompat.from(context)
		
		// PendingIntents for buttons (optional)
		val snoozeIntent = Intent(context, AlarmActionReceiver::class.java).apply {
			action = "ACTION_SNOOZE"
			putExtra("alarm_id", alarmId)
		}
		val snoozePending = PendingIntent.getBroadcast(
			context, alarmId * 100 + 1, snoozeIntent,
			PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
		)
		
		val dismissIntent = Intent(context, AlarmActionReceiver::class.java).apply {
			action = "ACTION_DISMISS"
			putExtra("alarm_id", alarmId)
		}
		val dismissPending = PendingIntent.getBroadcast(
			context, alarmId * 100 + 2, dismissIntent,
			PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
		)
		
		val builder = NotificationCompat.Builder(context, channelId)
			.setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
			.setContentTitle("Alarm starting soon!")
			.setContentText("Time left: 3 sec")
			.setPriority(NotificationCompat.PRIORITY_HIGH)
			.setAutoCancel(true)
			.setOnlyAlertOnce(true)
			.addAction(0, "Snooze", snoozePending)
			.addAction(0, "Dismiss", dismissPending)
		
		// Show initial notification
		notificationManager.notify(alarmId, builder.build())
		
		// Update countdown each second and remove after 3 sec
		val handler = Handler(Looper.getMainLooper())
		val startTime = System.currentTimeMillis()
		val totalSeconds = 3
		
		val runnable = object : Runnable {
			@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
			override fun run() {
				val elapsed = ((System.currentTimeMillis() - startTime) / 1000).toInt()
				val secondsLeft = totalSeconds - elapsed
				if (secondsLeft > 0) {
					// Update notification text
					val updatedBuilder = builder.setContentText("Time left: $secondsLeft sec")
					notificationManager.notify(alarmId, updatedBuilder.build())
					handler.postDelayed(this, 1000)
				} else {
					// Time's up — remove notification
					notificationManager.cancel(alarmId)
					handler.removeCallbacks(this)
				}
			}
		}
		handler.post(runnable)
	}
}
