package com.example.noteapp.platform

import platform.Foundation.NSDate
import platform.Foundation.timeIntervalSince1970

actual fun getCurrentTimeMillis(): Long {
	val seconds = NSDate().timeIntervalSince1970
	return (seconds * 1000).toLong()
}