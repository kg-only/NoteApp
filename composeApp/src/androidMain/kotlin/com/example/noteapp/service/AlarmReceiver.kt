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

class AlarmReceiver : BroadcastReceiver() {

    @OptIn(ExperimentalTime::class)
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun onReceive(context: Context, intent: Intent?) {
        val pendingResult = goAsync()
        val repository: AlarmRepository = inject<AlarmRepository>(AlarmRepository::class.java).value

        val alarmId = intent?.getIntExtra("alarm_id", 0)
        val alarmDescription = intent?.getStringExtra("alarm_description") ?: ""
        val alarmDateMillis = intent?.getLongExtra("alarm_date_millis", 0)

        if (alarmId == null || alarmDateMillis == null) {
            pendingResult.finish()
            return
        }

        showCountdownNotification(context, alarmId, alarmDescription)
        triggerVibration(context)
        playAlarmSound(context)
        wakeScreen(context)

        CoroutineScope(Dispatchers.IO).launch {
            repository.setNextAlarm(alarmId)
        }.invokeOnCompletion { pendingResult.finish() }

//		rescheduleNextAlarm(repository, scheduler, alarmId, alarmDateMillis) {
//			pendingResult.finish()
//		}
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
                VibrationEffect.createWaveform(pattern.toLongArray(), repeatIndex)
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

    @OptIn(ExperimentalTime::class)
    private fun rescheduleNextAlarm(
        repository: AlarmRepository,
        scheduler: AlarmScheduler,
        alarmId: Int,
        dateTimeMillis: Long,
        onComplete: () -> Unit
    ) {
        CoroutineScope(Dispatchers.IO).launch {
            val alarm = repository.getAlarmById(alarmId) ?: return@launch
            val dateTime = Instant
                .fromEpochMilliseconds(dateTimeMillis)
                .toLocalDateTime(TimeZone.currentSystemDefault())

            val newDates = alarm.dates.toMutableSet().apply {
                this.find { it == dateTime }?.minute?.plus(1)
            }

            val newAlarm = alarm.copy(dates = newDates)
            println("### newAlarm $newAlarm")
//			repository.replaceAlarm(alarm)
//			scheduler.schedule(newAlarm)
        }.invokeOnCompletion { onComplete() }
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    private fun showCountdownNotification(
        context: Context,
        alarmId: Int,
        alarmDescription: String
    ) {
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
            context, alarmId, dismissIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(alarmDescription)
            .setContentText(alarmDescription)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setOnlyAlertOnce(true)
            .addAction(0, "Snooze", snoozePending)
            .addAction(0, "Dismiss", dismissPending)

        // Show initial notification
        notificationManager.notify(alarmId, builder.build())
    }
}
