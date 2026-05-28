package com.example.fish_pendapat.utils

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import java.util.Calendar

object ReminderHelper {

    // Konstanta untuk request code
    private const val REMINDER_REQUEST_CODE = 0
    private const val TAG = "ReminderHelper"

    /**
     * Set reminder untuk waktu tertentu
     */
    fun setReminder(
        context: Context,
        hour: Int,
        minute: Int,
        title: String,
        message: String,
        targetActivity: Class<*>
    ) {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)

            // Jika waktu sudah lewat, set untuk besok
            if (before(Calendar.getInstance())) {
                add(Calendar.DAY_OF_MONTH, 1)
            }
        }

        // Setiap reminder didefinisikan judul, pesan dan Activity dituju saat di-klik
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("title", title)
            putExtra("message", message)
            putExtra("target_activity", targetActivity.name)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REMINDER_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        try {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                calendar.timeInMillis,
                pendingIntent
            )
            Log.d(TAG, "Reminder set successfully for ${calendar.time}")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to set reminder: ${e.message}")
        }
    }

    /**
     * Cancel reminder yang sudah di-set sebelumnya
     * Dipanggil saat user menyelesaikan transaksi atau membatalkan
     */
    fun cancelReminder(context: Context) {
        val intent = Intent(context, ReminderReceiver::class.java)

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REMINDER_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

        try {
            // Cancel alarm
            alarmManager.cancel(pendingIntent)
            pendingIntent.cancel()
            Log.d(TAG, "Reminder cancelled successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to cancel reminder: ${e.message}")
        }
    }

    /**
     * Check apakah reminder sedang aktif
     */
    fun isReminderActive(context: Context): Boolean {
        val intent = Intent(context, ReminderReceiver::class.java)

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REMINDER_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )

        return pendingIntent != null
    }
}