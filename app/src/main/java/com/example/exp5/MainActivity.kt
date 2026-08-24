package com.example.exp5

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var nameEditText: TextInputEditText
    private lateinit var usnEditText: TextInputEditText

    private val channelId = "student_notification_channel"

    private val notificationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                // Permission granted
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        nameEditText = findViewById(R.id.nameEditText)
        usnEditText = findViewById(R.id.usnEditText)

        val welcomeButton =
            findViewById<MaterialButton>(
                R.id.welcomeNotificationButton
            )

        val academicButton =
            findViewById<MaterialButton>(
                R.id.academicNotificationButton
            )

        val priorityButton =
            findViewById<MaterialButton>(
                R.id.priorityNotificationButton
            )

        createNotificationChannel()

        requestNotificationPermission()

        welcomeButton.setOnClickListener {
            sendWelcomeNotification()
        }

        academicButton.setOnClickListener {
            sendAcademicNotification()
        }

        priorityButton.setOnClickListener {
            sendPriorityNotification()
        }
    }

    private fun createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                channelId,
                "Student Notifications",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {

                description =
                    "Channel for student notifications"

            }

            val notificationManager =
                getSystemService(
                    NotificationManager::class.java
                )

            notificationManager.createNotificationChannel(
                channel
            )
        }
    }

    private fun requestNotificationPermission() {

        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
        ) {

            if (
                checkSelfPermission(
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {

                notificationPermissionLauncher.launch(
                    Manifest.permission.POST_NOTIFICATIONS
                )
            }
        }
    }

    private fun getStudentName(): String {

        val name =
            nameEditText.text.toString().trim()

        return if (name.isEmpty()) {
            "Student"
        } else {
            name
        }
    }

    private fun getStudentUSN(): String {

        val usn =
            usnEditText.text.toString().trim()

        return if (usn.isEmpty()) {
            "Not Available"
        } else {
            usn
        }
    }

    private fun createPendingIntent(): PendingIntent {

        val intent =
            Intent(this, MainActivity::class.java)

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

        return PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or
                    PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun sendWelcomeNotification() {

        val name = getStudentName()

        val notification =
            NotificationCompat.Builder(
                this,
                channelId
            )
                .setSmallIcon(
                    android.R.drawable.ic_dialog_info
                )
                .setContentTitle(
                    "Welcome, $name! 👋"
                )
                .setContentText(
                    "Your notification system is now active."
                )
                .setStyle(
                    NotificationCompat.BigTextStyle()
                        .bigText(
                            "Hello $name! Welcome to " +
                                    "the Android Notification Lab. " +
                                    "You have successfully triggered " +
                                    "a personalized notification."
                        )
                )
                .setPriority(
                    NotificationCompat.PRIORITY_HIGH
                )
                .setContentIntent(
                    createPendingIntent()
                )
                .setAutoCancel(true)
                .build()

        NotificationManagerCompat
            .from(this)
            .notify(
                101,
                notification
            )
    }

    private fun sendAcademicNotification() {

        val name = getStudentName()

        val usn = getStudentUSN()

        val notification =
            NotificationCompat.Builder(
                this,
                channelId
            )
                .setSmallIcon(
                    android.R.drawable.ic_dialog_email
                )
                .setContentTitle(
                    "Academic Update 📚"
                )
                .setContentText(
                    "$name • $usn"
                )
                .setStyle(
                    NotificationCompat.BigTextStyle()
                        .bigText(
                            "Student: $name\n" +
                                    "USN: $usn\n\n" +
                                    "Your academic notification " +
                                    "has been generated successfully."
                        )
                )
                .setPriority(
                    NotificationCompat.PRIORITY_DEFAULT
                )
                .setContentIntent(
                    createPendingIntent()
                )
                .setAutoCancel(true)
                .build()

        NotificationManagerCompat
            .from(this)
            .notify(
                102,
                notification
            )
    }

    private fun sendPriorityNotification() {

        val name = getStudentName()

        val notification =
            NotificationCompat.Builder(
                this,
                channelId
            )
                .setSmallIcon(
                    android.R.drawable.ic_dialog_alert
                )
                .setContentTitle(
                    "⚡ Priority Alert"
                )
                .setContentText(
                    "Attention required, $name!"
                )
                .setStyle(
                    NotificationCompat.BigTextStyle()
                        .bigText(
                            "Priority notification for $name.\n\n" +
                                    "This demonstrates a high-priority " +
                                    "Android notification using " +
                                    "NotificationCompat."
                        )
                )
                .setPriority(
                    NotificationCompat.PRIORITY_HIGH
                )
                .setContentIntent(
                    createPendingIntent()
                )
                .setAutoCancel(true)
                .build()

        NotificationManagerCompat
            .from(this)
            .notify(
                103,
                notification
            )
    }
}