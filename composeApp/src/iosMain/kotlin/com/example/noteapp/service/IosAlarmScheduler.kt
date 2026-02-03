package com.example.noteapp.service

import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.repository.alarm.AlarmScheduler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import platform.Foundation.NSCalendar
import platform.Foundation.NSCalendarUnitDay
import platform.Foundation.NSCalendarUnitHour
import platform.Foundation.NSCalendarUnitMinute
import platform.Foundation.NSCalendarUnitMonth
import platform.Foundation.NSCalendarUnitYear
import platform.Foundation.NSDate
import platform.Foundation.dateWithTimeIntervalSince1970
import platform.Foundation.setValue
import platform.UserNotifications.UNCalendarNotificationTrigger
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationAction
import platform.UserNotifications.UNNotificationActionOptionDestructive
import platform.UserNotifications.UNNotificationActionOptionNone
import platform.UserNotifications.UNNotificationCategory
import platform.UserNotifications.UNNotificationCategoryOptionNone
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNNotificationSound
import platform.UserNotifications.UNUserNotificationCenter
import kotlin.time.ExperimentalTime

class IosAlarmScheduler : AlarmScheduler {
    @OptIn(ExperimentalTime::class)
    override suspend fun schedule(alarmModel: AlarmModel) = withContext(Dispatchers.Main) {
        val dateToSchedule = alarmModel.dates.firstOrNull() ?: return@withContext
        val dateInMillis =
            dateToSchedule.toInstant(TimeZone.currentSystemDefault()).toEpochMilliseconds()
        val date = NSDate.dateWithTimeIntervalSince1970(
            dateInMillis / 1000.0
        )

        val center = UNUserNotificationCenter.currentNotificationCenter()

        // Категория и действия (Snooze / Dismiss)
        val snoozeAction = UNNotificationAction.actionWithIdentifier(
            "SNOOZE_ACTION",
            "Snooze",
            UNNotificationActionOptionNone
        )
        val dismissAction = UNNotificationAction.actionWithIdentifier(
            "DISMISS_ACTION",
            "Dismiss",
            UNNotificationActionOptionDestructive
        )

        val category = UNNotificationCategory.categoryWithIdentifier(
            "ALARM_CATEGORY",
            listOf(snoozeAction, dismissAction),
            emptyList<String>(),
            UNNotificationCategoryOptionNone
        )
        center.setNotificationCategories(setOf(category))

        // Содержимое уведомления
        val content = UNMutableNotificationContent()

        content.setValue("Alarm", forKey = "title")
        content.setValue(alarmModel.description, forKey = "body")
        content.setValue(UNNotificationSound.soundNamed("alarm.caf"), forKey = "sound")
        content.setValue("ALARM_CATEGORY", forKey = "categoryIdentifier")

        val components = NSCalendar.currentCalendar.components(
            NSCalendarUnitYear or
                    NSCalendarUnitMonth or
                    NSCalendarUnitDay or
                    NSCalendarUnitHour or
                    NSCalendarUnitMinute,
            fromDate = date
        )

        val trigger = UNCalendarNotificationTrigger.triggerWithDateMatchingComponents(
            components,
            false
        )
        val request = UNNotificationRequest.requestWithIdentifier(
            alarmModel.id.toString(), content, trigger
        )

        center.addNotificationRequest(request) { error ->
            if (error != null) {
//                println("### iOS: error scheduling notification: $error")
            } else {
//                println("### iOS: scheduled alarm in $delay seconds")
            }
        }
    }

    override fun cancel(alarmId: Int) {
        val center = UNUserNotificationCenter.currentNotificationCenter()
        center.removeAllPendingNotificationRequests()
    }
}
