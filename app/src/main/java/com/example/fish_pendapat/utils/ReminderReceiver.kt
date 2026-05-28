package com.example.fish_pendapat.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.fish_pendapat.BaseActivity
import com.example.fish_pendapat.EwalletActivity

class ReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        /**
        Aksi yang dilakukan saat reminder berhasil dipanggil.
        Dalam contoh ini ialah menampilkan NotificationHelper
         **/

        val title           = intent.getStringExtra("title") ?: "Reminder"
        val message         = intent.getStringExtra("message") ?: "Anda memiliki transaksi yang belum diselesaikan!"
        val targetClassName = intent.getStringExtra("target_activity")

        val targetIntent = if (!targetClassName.isNullOrEmpty()) {
            val clazz = Class.forName(targetClassName)
            Intent(context, clazz).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
        } else {
            Intent(context, EwalletActivity::class.java)
        }

        NotificationHelper.showNotification(
            context = context,
            title = title,
            message = message,
            intent = targetIntent
        )
    }
}