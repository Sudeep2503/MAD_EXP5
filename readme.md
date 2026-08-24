# Experiment 5: Android Application to Display Notifications

## Student Details

- **Name:** Sudeep J S
- **USN:** 25MCAR0134
- **Course:** MCA-General
- **Experiment:** 5
- **Title:** Create an Android Application to Display Notifications

---

# Aim

To develop an Android application that demonstrates the creation and display of notifications using **Notification Channels**, **NotificationCompat**, **NotificationManagerCompat**, and Android notification permissions.

---

# Objective

- Understand the concept of Android Notifications.
- Create and configure Notification Channels.
- Handle notification permission on Android 13 and above.
- Create personalized notifications using user input.
- Display the student's Name and USN in a notification.
- Implement different types of notifications.
- Demonstrate high-priority notifications.
- Understand the use of `NotificationCompat`.
- Understand the use of `NotificationManagerCompat`.
- Use `PendingIntent` to interact with notifications.
- Develop a colorful, futuristic, and aesthetic Android user interface.
- Test the application using different test cases.

---

# Technology Used

- Android Studio
- Kotlin
- Android SDK
- XML Layouts
- Android Notifications
- NotificationCompat
- NotificationManagerCompat
- Notification Channels
- Android Runtime Permissions
- Material Components
- Custom Android View
- Canvas Animation
- Git
- GitHub

---

# Concept

An **Android Notification** is a message displayed by the Android operating system outside the application's user interface.

Notifications are used to inform users about important events, updates, reminders, alerts, and application activities.

Notifications can appear in:

- Status Bar
- Notification Shade
- Lock Screen
- Heads-up Notification Area

Modern Android applications use **Notification Channels** to organize notifications based on their purpose and importance.

Android 8.0 and above requires applications to create a Notification Channel before displaying notifications. Android 13 and above requires applications to request notification permission from the user.

In this experiment, the application demonstrates different types of notifications using `NotificationCompat` and `NotificationManagerCompat`.

---

# Notification Channel

A **Notification Channel** defines how notifications from an application behave.

Example:

```kotlin
val channel = NotificationChannel(
    CHANNEL_ID,
    "Student Notifications",
    NotificationManager.IMPORTANCE_HIGH
)

val notificationManager =
    getSystemService(NotificationManager::class.java)

notificationManager.createNotificationChannel(channel)
```

---

# Notification Permission

Starting from Android 13, applications must request permission before displaying notifications.

```xml
<uses-permission
    android:name="android.permission.POST_NOTIFICATIONS" />
```

The application checks whether notification permission has been granted and requests it when required.

---

# Scenario

A student-oriented Android application named **Notification Hub** is developed to demonstrate Android Notifications.

The application allows the user to enter:

- Name
- USN

The user can then generate:

- **Welcome Notification**
- **Academic Notification**
- **Priority Notification**

The Welcome Notification displays a personalized greeting. The Academic Notification displays the student's Name and USN. The Priority Notification demonstrates a high-priority alert.

The application follows this flow:

```text
Notification Hub
      │
      │ Enter Name + USN
      ▼
Notification Dashboard
      │
      ├──────────────────────┐
      │                      │
      ▼                      ▼
Welcome Notification    Academic Notification
      │                      │
      ▼                      ▼
Personalized Message    Name + USN Details
      │
      ▼
Priority Notification
      │
      ▼
High Priority Alert
      │
      ▼
Android Notification Panel
```

The application also uses a colorful animated background to provide a modern, futuristic, and aesthetic user interface.

---

# Project Structure

```text
exp5/
│
├── app/
│   ├── manifests/
│   │   └── AndroidManifest.xml
│   │
│   ├── kotlin+java/
│   │   └── com.example.exp5/
│   │       ├── MainActivity.kt
│   │       └── AnimatedBackgroundView.kt
│   │
│   ├── res/
│   │   ├── drawable/
│   │   ├── layout/
│   │   │   └── activity_main.xml
│   │   ├── mipmap/
│   │   ├── values/
│   │   │   ├── colors.xml
│   │   │   ├── strings.xml
│   │   │   └── themes.xml
│   │   └── xml/
│   │
│   └── build.gradle.kts
│
├── screenshots/
│   ├── notification_hub.png
│   ├── welcome_notification.png
│   ├── academic_notification.png
│   └── priority_notification.png
│
├── Gradle Scripts/
└── README.md
```

---

# Application Screen

## Notification Hub

The main application screen provides a modern notification dashboard containing:

- Student Name input field.
- Student USN input field.
- Welcome Notification option.
- Academic Notification option.
- Priority Notification option.

### Screenshot

![Notification Hub](screenshots/notification_hub.png)

---

# Welcome Notification

The Welcome Notification displays a personalized greeting using the student's name.

```text
Welcome, Sudeep J S! 👋

Your notification system is now active.
```

### Screenshot

![Welcome Notification](screenshots/welcome_notification.png)

---

# Academic Notification

The Academic Notification displays the student's academic information.

```text
Academic Update 📚

Student: Sudeep J S
USN: 25MCAR0134
```

### Screenshot

![Academic Notification](screenshots/academic_notification.png)

---

# Priority Notification

The Priority Notification demonstrates a high-priority alert.

```text
⚡ Priority Alert

Attention required, Sudeep J S!
```

Example:

```kotlin
.setPriority(NotificationCompat.PRIORITY_HIGH)
```

### Screenshot

![Priority Notification](screenshots/priority_notification.png)

---

# Notification Implementation

The application uses `NotificationCompat.Builder` to create notifications.

```kotlin
val notification = NotificationCompat.Builder(
    this,
    CHANNEL_ID
)
    .setSmallIcon(R.drawable.ic_notification)
    .setContentTitle("Welcome!")
    .setContentText("Your notification is active.")
    .setPriority(NotificationCompat.PRIORITY_HIGH)
    .setAutoCancel(true)
    .build()
```

The notification is displayed using:

```kotlin
NotificationManagerCompat
    .from(this)
    .notify(
        NOTIFICATION_ID,
        notification
    )
```

---

# PendingIntent Implementation

The application uses a `PendingIntent` so that the user can return to the application when a notification is selected.

```kotlin
val intent = Intent(this, MainActivity::class.java)

val pendingIntent = PendingIntent.getActivity(
    this,
    0,
    intent,
    PendingIntent.FLAG_UPDATE_CURRENT or
        PendingIntent.FLAG_IMMUTABLE
)
```

---

# Output

The application launches successfully and displays the Notification Hub.

The user can enter:

```text
Name : Sudeep J S
USN  : 25MCAR0134
```

The application provides options for:

```text
WELCOME NOTIFICATION

ACADEMIC NOTIFICATION

PRIORITY NOTIFICATION
```

---

# Test Cases

## Test Case 1

**Test Case ID:** TC-01

### Objective

Verify that the application launches successfully and accepts the student's Name and USN.

### Input

```text
Name : Sudeep J S
USN  : 25MCAR0134
```

### Expected Output

The application should display the Notification Hub with Name and USN input fields and notification options.

### Actual Output

The application successfully launched and displayed the Notification Hub. The student's Name and USN were successfully entered.

### Status

**PASS**

### Screenshot

![Test Case 1](![alt text](<Screenshot 2026-08-24 204116.png>))

---

## Test Case 2

**Test Case ID:** TC-02

### Objective

Verify that the Welcome Notification is successfully generated and displayed.

### Input

1. Launch the application.
2. Enter the student's Name.
3. Allow notification permission.
4. Click **Welcome Notification**.

### Expected Output

```text
Welcome, Sudeep J S! 👋

Your notification system is now active.
```

### Actual Output

The personalized Welcome Notification was successfully generated and displayed.

### Status

**PASS**

### Screenshot

![Test Case 2](![alt text](<Screenshot 2026-08-24 204150.png>))

---

## Test Case 3

**Test Case ID:** TC-03

### Objective

Verify that the Academic Notification correctly displays the student's Name and USN.

### Input

```text
Name : Sudeep J S
USN  : 25MCAR0134
```

Click **Academic Notification**.

### Expected Output

```text
Academic Update 📚

Student: Sudeep J S
USN: 25MCAR0134
```

### Actual Output

The Academic Notification was successfully generated and displayed the student's Name and USN.

### Status

**PASS**

### Screenshot

![Test Case 3](![alt text](<Screenshot 2026-08-24 204201.png>))

---

# Test Case Summary

| Test Case ID | Feature Tested | Expected Result | Status |
|---|---|---|---|
| TC-01 | Application Launch + Student Details | Name and USN fields displayed successfully | PASS |
| TC-02 | Welcome Notification | Personalized notification displayed successfully | PASS |
| TC-03 | Academic Notification | Student Name and USN displayed in notification | PASS |

---

# Notification Flow

```text
MainActivity
      │
      │ Enter Name + USN
      ▼
Notification Button Click
      │
      ▼
Retrieve User Information
      │
      ▼
NotificationCompat.Builder
      │
      ├────────────────────────┐
      │                        │
      ▼                        ▼
Welcome Notification    Academic Notification
      │                        │
      ▼                        ▼
Personalized Message    Name + USN
      │
      ▼
Priority Notification
      │
      ▼
High Priority Alert
      │
      ▼
NotificationManagerCompat
      │
      ▼
Android Notification Panel
```

---

# Key Components

## NotificationCompat

`NotificationCompat` is used to create notifications compatible with different Android versions.

It configures:

- Notification icon.
- Notification title.
- Notification message.
- Priority.
- Notification style.
- PendingIntent.
- Auto-cancel behavior.

## NotificationManagerCompat

`NotificationManagerCompat` is responsible for displaying the notification through the Android system.

## NotificationChannel

A Notification Channel is required on Android 8.0 and above and defines the notification's purpose and importance.

## POST_NOTIFICATIONS Permission

Android 13 and above requires applications to request notification permission before displaying notifications.

---

# UI/UX Features

The application uses a modern and colorful interface.

The main UI features include:

- Animated colorful background.
- Futuristic visual design.
- Modern card-based layout.
- Rounded UI components.
- Material Design components.
- Colorful notification buttons.
- Clear typography hierarchy.
- High-contrast text.
- Responsive layout.

The animated background is implemented using a custom Android View and Android Canvas animation APIs.

---

# Learning Outcome

After completing this experiment, the following concepts were understood:

- Android Notifications.
- Notification Channels.
- NotificationCompat.
- NotificationManagerCompat.
- Notification Permissions.
- `POST_NOTIFICATIONS`.
- Android 13 notification requirements.
- Notification priority levels.
- High-priority notifications.
- Dynamic notification content.
- `PendingIntent`.
- Android system interaction.
- Kotlin-based Android development.
- Material Design.
- Android UI/UX design.
- Custom View and Canvas-based animation.

---

# Conclusion

The Android application for displaying **Notifications** was successfully developed and tested.

The application demonstrated the use of **Notification Channels**, **NotificationCompat**, and **NotificationManagerCompat** to create and display different types of notifications.

Personalized notifications were generated using the student's Name and USN:

```text
Name: Sudeep J S
USN: 25MCAR0134
```

The experiment demonstrated a Welcome Notification, an Academic Notification, and a high-priority Priority Notification.

The application also handled notification permission requirements for modern Android versions and used `PendingIntent` for notification interaction.

The experiment provided practical understanding of **Android Notifications, Notification Channels, Notification Permissions, Dynamic Notification Content, Notification Priority, and Android system interaction**.
