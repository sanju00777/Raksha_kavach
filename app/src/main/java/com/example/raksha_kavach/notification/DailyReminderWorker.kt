package com.example.raksha_kavach.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.*
import java.util.Calendar
import java.util.concurrent.TimeUnit

class DailyReminderWorker(
    context: Context,
    params: WorkerParameters
) : Worker(context, params) {

    override fun doWork(): Result {
        showNotification()
        return Result.success()
    }

    private fun showNotification() {
        val channelId = "safety_reminder"
        val notificationManager =
            applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Safety Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Daily safety reminders for workers"
            }
            notificationManager.createNotificationChannel(channel)
        }

        val tips = listOf(
            "🔧 Check all PPE before starting work today!",
            "⚠️ Never skip your safety gear — helmets save lives!",
            "🦺 Steel-toe boots protect against falling objects. Wear them!",
            "🧤 Gloves prevent burns, cuts, and chemical exposure.",
            "🔥 Know your fire exits and extinguisher locations.",
            "📋 Report every Near Miss — prevention starts with awareness.",
            "👷 Your safety matters. Protect yourself and your coworkers."
        )

        val notification = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Raksha-Kavach — Start of Day")
            .setContentText(tips.random())
            .setStyle(NotificationCompat.BigTextStyle().bigText(tips.random()))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1001, notification)
    }

    companion object {
        fun schedule(context: Context) {
            val now = Calendar.getInstance()
            val target = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 7)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
            }

            if (now.after(target)) {
                target.add(Calendar.DAY_OF_MONTH, 1)
            }

            val initialDelay = target.timeInMillis - now.timeInMillis

            val request = PeriodicWorkRequestBuilder<DailyReminderWorker>(
                1, TimeUnit.DAYS
            )
                .setInitialDelay(initialDelay, TimeUnit.MILLISECONDS)
                .addTag("daily_safety_reminder")
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "daily_safety_reminder",
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }
    }
}
