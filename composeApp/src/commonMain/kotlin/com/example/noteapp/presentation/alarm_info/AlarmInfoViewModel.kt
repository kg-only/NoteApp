package com.example.noteapp.presentation.alarm_info

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.presentation.utils.datesBetween
import com.example.noteapp.repository.alarm.AlarmRepository
import kotlinx.coroutines.delay
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.minus
import kotlinx.datetime.plus

class AlarmInfoViewModel(
    private val repository: AlarmRepository,
) : BaseViewModel<AlarmInfoState>(AlarmInfoState()) {

    init {
        initial()
    }

    override fun updateLoading(isLoading: Boolean) {
        updateState { it.copy(isLoading = isLoading) }
    }

    fun onIntent(intent: AlarmInfoIntent) {
        when (intent) {
            is AlarmInfoIntent.Save -> saveAlarm()
            is AlarmInfoIntent.UpdateDescription -> updateState { it.copy(description = intent.description) }
            is AlarmInfoIntent.UpdateCurrentMonth -> updateCurrentMonth(intent.isNext)
            is AlarmInfoIntent.UpdateDatesFromWeek -> updateDatesFromWeek(intent.dayOfWeek)
            is AlarmInfoIntent.UpdateDatesFromDate -> updateDatesFromDate(intent.date)
            is AlarmInfoIntent.UpdateTime -> updateTime(intent.hour, intent.minutes)
        }
    }

    private fun initial() {
        val savedAlarm = repository.getSavedAlarm()
        if (savedAlarm != null) {
            val selectedDates = savedAlarm.dates.map { it.date }.toSet()
            val selectedHour = savedAlarm.dates.first().hour
            val selectedMinute = savedAlarm.dates.first().minute
            updateState {
                it.copy(
                    alarm = savedAlarm,
                    isEdit = true,
                    selectedDates = selectedDates,
                    selectedHour = selectedHour,
                    selectedMinute = selectedMinute
                )
            }
        } else {
            updateState { it.copy(isEdit = false) }
        }
    }

    private fun updateCurrentMonth(isNext: Boolean) {
        val month =
            if (isNext) stateValue.currentMonth.plus(DatePeriod(months = 1))
            else stateValue.currentMonth.minus(DatePeriod(months = 1))
        updateState { it.copy(currentMonth = month) }
    }

    private fun updateDatesFromWeek(dayOfWeek: DayOfWeek) {
        val startDate = stateValue.now.date
        val endDate = startDate.plus(DatePeriod(months = 12))
        val weekdayDates =
            datesBetween(startDate, endDate).filter { it.dayOfWeek == dayOfWeek }

        if (weekdayDates.isNotEmpty()) {
            val allSelected = weekdayDates.all { stateValue.selectedDates.contains(it) }
            val selectedDates =
                if (allSelected) stateValue.selectedDates - weekdayDates.toSet() // Unselect all dates of this weekday
                else stateValue.selectedDates + weekdayDates // Select all dates of this weekday for next 12 months

            updateState { it.copy(selectedDates = selectedDates) }
        }
    }

    private fun updateDatesFromDate(date: LocalDate) {
        val isPast = date < stateValue.now.date
        if (isPast) return

        val isSelected = stateValue.selectedDates.contains(date)
        val selectedDates = if (isSelected) stateValue.selectedDates - date
        else stateValue.selectedDates + date
        updateState { it.copy(selectedDates = selectedDates) }
    }

    private fun updateTime(hour: Int, minute: Int) = updateState {
        it.copy(selectedHour = hour, selectedMinute = minute)
    }

    private fun saveAlarm() = launchWithoutLoading {
        if (stateValue.isEdit) editAlarm()
        else addAlarm()
    }

    private suspend fun editAlarm() {
        val selectedDates = getResultDates() ?: return
        val alarm = stateValue.alarm ?: return
        val description = stateValue.description ?: ""
        val editedAlarm = alarm.copy(dates = selectedDates, description = description)
        repository.updateAlarm(editedAlarm)
        navigateBack()
    }

    private suspend fun addAlarm() {
        try {
            println("### addAlarm")
            val selectedDates = getResultDates() ?: return
            println("### addAlarm2")

            val alarmModel = AlarmModel(
                dates = selectedDates,
                datesConst = selectedDates,
                description = stateValue.description ?: ""
            )

            println("### addAlarm3")
            repository.addAlarm(alarmModel)
            println("### addAlarm4")
            navigateBack()

        } catch (t: Throwable) {
            println("### addAlarm ERROR: ${t.message}")
            t.printStackTrace()
        }
    }



    private fun getResultDates(): Set<LocalDateTime>? {
        val selectedDates = stateValue.selectedDates.map { dateTime ->
            LocalDateTime(
                date = dateTime,
                time = LocalTime(hour = stateValue.selectedHour, minute = stateValue.selectedMinute)
            )
        }.toSet()

        return selectedDates.ifEmpty {
            updateError("Выберите дату!")
            null
        }
    }

    private fun updateError(error: String) = launchWithoutLoading {
        updateState { it.copy(snackBarError = error) }
        delay(200)
        updateState { it.copy(snackBarError = null) } //clear after showing
    }

    private fun navigateBack() = updateState { it.copy(isPop = true) }
}