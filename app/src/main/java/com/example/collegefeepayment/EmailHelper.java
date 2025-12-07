package com.example.collegefeepayment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public class EmailHelper {

    // Send email using Intent
    public static void sendEmail(Context context, String recipientEmail,
                                 String subject, String body) {
        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("message/rfc822");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{recipientEmail});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        emailIntent.putExtra(Intent.EXTRA_TEXT, body);

        try {
            context.startActivity(Intent.createChooser(emailIntent, "Choose Email Client"));
        } catch (android.content.ActivityNotFoundException ex) {
            CustomToast.showErrorToast(context, "No email client installed!");
        }
    }

    // Send email using ACTION_SENDTO (more reliable)
    public static void sendEmailSendTo(Context context, String recipientEmail,
                                       String subject, String body) {
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:")); // only email apps
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{recipientEmail});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        emailIntent.putExtra(Intent.EXTRA_TEXT, body);

        try {
            context.startActivity(emailIntent);
        } catch (android.content.ActivityNotFoundException ex) {
            CustomToast.showErrorToast(context, "No email client installed!");
        }
    }

    // Generate payment receipt email body
    public static String generatePaymentReceiptEmail(String studentName,
                                                     String enrollmentNumber,
                                                     String course,
                                                     double amount,
                                                     String paymentId) {
        return "Dear " + studentName + ",\n\n" +
                "Your fee payment has been successfully processed.\n\n" +
                "PAYMENT DETAILS:\n" +
                "================\n" +
                "Student Name: " + studentName + "\n" +
                "Enrollment Number: " + enrollmentNumber + "\n" +
                "Course: " + course + "\n" +
                "Amount Paid: ₹" + String.format("%.2f", amount) + "\n" +
                "Payment ID: " + paymentId + "\n" +
                "Payment Date: " + new java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a",
                java.util.Locale.getDefault()).format(new java.util.Date()) + "\n" +
                "Payment Method: Online (Razorpay)\n\n" +
                "This is an auto-generated receipt. Please keep this for your records.\n\n" +
                "If you have any queries, please contact the college office.\n\n" +
                "Best Regards,\n" +
                "College Administration";
    }

    // Generate payment receipt email subject
    public static String generateReceiptSubject(String enrollmentNumber) {
        return "Fee Payment Receipt - " + enrollmentNumber;
    }
}
