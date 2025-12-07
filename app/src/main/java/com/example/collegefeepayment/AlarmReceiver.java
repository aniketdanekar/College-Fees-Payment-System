package com.example.collegefeepayment;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AlarmReceiver extends BroadcastReceiver {

    private static final String CHANNEL_ID = "fee_reminder_channel";
    private static final int NOTIFICATION_ID = 100;

    @Override
    public void onReceive(Context context, Intent intent) {
        // Get current date and time when alarm triggers
        String currentDateTime = getCurrentDateTime();
        String currentDate = getCurrentDate();
        String currentTime = getCurrentTime();

        // Create notification with date and time
        createNotificationChannel(context);
        showNotification(context, currentDate, currentTime, currentDateTime);
    }

    // NEW METHOD: Get current date and time in readable format
    private String getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());
        return sdf.format(new Date());
    }

    // NEW METHOD: Get current date only
    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        return sdf.format(new Date());
    }

    // NEW METHOD: Get current time only
    private String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        return sdf.format(new Date());
    }

    private void createNotificationChannel(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Fee Reminder Channel";
            String description = "Channel for fee deadline reminders";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);

            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }
    }

    // UPDATED METHOD: Now includes date and time parameters
    private void showNotification(Context context, String date, String time, String fullDateTime) {
        Intent notificationIntent = new Intent(context, MainActivity.class);
        notificationIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                0,
                notificationIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Default notification sound
        Uri alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM);
        if (alarmSound == null) {
            alarmSound = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        }

        // UPDATED: Enhanced notification with date and time
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("⚠️ Fee Payment Deadline Alert!")
                // NEW: Show time in sub-text
                .setSubText(time)
                // NEW: Enhanced content with date
                .setContentText("Deadline: " + date + " - Pay your fees immediately!")
                // NEW: Expanded big text with full date and time
                .setStyle(new NotificationCompat.BigTextStyle()
                        .bigText("🔔 URGENT: Fee Payment Reminder\n\n" +
                                "Date: " + date + "\n" +
                                "Time: " + time + "\n\n" +
                                "Your college fee payment deadline is today. Please pay immediately to avoid late fees!\n\n" +
                                "Reminder sent: " + fullDateTime))
                // NEW: Set timestamp to show when notification was triggered
                .setWhen(System.currentTimeMillis())
                // NEW: Show timestamp on notification
                .setShowWhen(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setSound(alarmSound)
                .setVibrate(new long[]{1000, 1000, 1000, 1000})
                .setContentIntent(pendingIntent)
                // NEW: Add action buttons
                .addAction(R.drawable.ic_notification, "Pay Now", pendingIntent)
                // NEW: Show notification even in Do Not Disturb mode
                .setCategory(NotificationCompat.CATEGORY_ALARM);

        NotificationManager notificationManager =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (notificationManager != null) {
            notificationManager.notify(NOTIFICATION_ID, builder.build());
        }
    }
}
