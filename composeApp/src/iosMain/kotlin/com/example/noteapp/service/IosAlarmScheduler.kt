package com.example.noteapp.service

import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.platform.getCurrentTimeMillis
import com.example.noteapp.repository.alarm.AlarmScheduler
import platform.Foundation.setValue
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationAction
import platform.UserNotifications.UNNotificationActionOptionDestructive
import platform.UserNotifications.UNNotificationActionOptionNone
import platform.UserNotifications.UNNotificationCategory
import platform.UserNotifications.UNNotificationCategoryOptionNone
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNNotificationSound
import platform.UserNotifications.UNTimeIntervalNotificationTrigger
import platform.UserNotifications.UNUserNotificationCenter
import kotlin.math.max

class IosAlarmScheduler : AlarmScheduler {
	//
//	override fun schedule(alarmModel: AlarmModel) {
//		val center = UNUserNotificationCenter.currentNotificationCenter()
//
//		// Категория и действия (Snooze / Dismiss)
//		val snoozeAction = UNNotificationAction.actionWithIdentifier(
//			"SNOOZE_ACTION",
//			"Snooze",
//			UNNotificationActionOptionNone
//		)
//		val dismissAction = UNNotificationAction.actionWithIdentifier(
//			"DISMISS_ACTION",
//			"Dismiss",
//			UNNotificationActionOptionDestructive
//		)
//
//		val category = UNNotificationCategory.categoryWithIdentifier(
//			"ALARM_CATEGORY",
//			listOf(snoozeAction, dismissAction),
//			emptyList<String>(),
//			UNNotificationCategoryOptionNone
//		)
//		center.setNotificationCategories(setOf(category))
//
//		// Содержимое уведомления
//		val content = UNMutableNotificationContent()
//
//		content.setValue("Alarm", forKey = "title")
//		content.setValue(alarmModel.label, forKey = "body")
//		content.setValue(UNNotificationSound.defaultSound(), forKey = "sound")
//		content.setValue("ALARM_CATEGORY", forKey = "categoryIdentifier")
//
//		// Интервал до срабатывания в секундах (>=1)
//		val nowMillis = getCurrentTimeMillis() * 1000.0
//		val delay = max(10.0, (alarmModel.timeMillis - nowMillis) / 1000.0)
//
//		val trigger = UNTimeIntervalNotificationTrigger.triggerWithTimeInterval(delay, false)
//		val request = UNNotificationRequest.requestWithIdentifier(
//			alarmModel.id.toString(), content, trigger
//		)
//
//		center.addNotificationRequest(request) { error ->
//			if (error != null) {
//				println("### iOS: error scheduling notification: $error")
//			} else {
//				println("### iOS: scheduled alarm in $delay seconds")
//			}
//		}
//	}
//
//	override fun cancel(alarmId: Int) {
//		val center = UNUserNotificationCenter.currentNotificationCenter()
//		center.removeAllPendingNotificationRequests()
//	}
	override fun schedule(alarmModel: AlarmModel) {
		TODO("Not yet implemented")
	}
	
	override fun cancel(alarmId: Int) {
		TODO("Not yet implemented")
	}
}
