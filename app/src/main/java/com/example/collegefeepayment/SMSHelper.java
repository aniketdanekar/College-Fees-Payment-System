package com.example.collegefeepayment;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.telephony.SmsManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class SMSHelper {

    private static final int SMS_PERMISSION_CODE = 101;

    // Check if SMS permission is granted
    public static boolean checkSMSPermission(Activity activity) {
        return ContextCompat.checkSelfPermission(activity,
                Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED;
    }

    // Request SMS permission
    public static void requestSMSPermission(Activity activity) {
        ActivityCompat.requestPermissions(activity,
                new String[]{Manifest.permission.SEND_SMS},
                SMS_PERMISSION_CODE);
    }

    // Send SMS message
    public static void sendSMS(String phoneNumber, String message) {
        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNumber, null, message, null, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Generate payment receipt SMS
    public static String generatePaymentReceiptSMS(String studentName,
                                                   String enrollmentNumber,
                                                   double amount,
                                                   String paymentId) {
        return "Payment Successful!\n\n" +
                "Student: " + studentName + "\n" +
                "Enrollment: " + enrollmentNumber + "\n" +
                "Amount Paid: ₹" + String.format("%.2f", amount) + "\n" +
                "Payment ID: " + paymentId + "\n" +
                "Date: " + new java.text.SimpleDateFormat("dd/MM/yyyy hh:mm a",
                java.util.Locale.getDefault()).format(new java.util.Date()) + "\n\n" +
                "Thank you for your payment!";
    }

    // Generate deadline reminder SMS
    public static String generateDeadlineReminderSMS(String studentName, String deadline) {
        return "Fee Payment Reminder\n\n" +
                "Dear " + studentName + ",\n" +
                "Your fee payment deadline is " + deadline + ".\n" +
                "Please pay your fees to avoid late charges.\n\n" +
                "College Administration";
    }
}
