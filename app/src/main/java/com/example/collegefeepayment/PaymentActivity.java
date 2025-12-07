package com.example.collegefeepayment;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.collegefeepayment.BuildConfig;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;
import org.json.JSONException;
import org.json.JSONObject;

public class PaymentActivity extends AppCompatActivity implements PaymentResultListener {

    private TextView tvStudentInfo, tvPaymentAmount;
    private EditText etPhoneNumber, etEmail;
    private Button btnPayNow;
    private String studentName;
    private String enrollmentNumber;
    private String course;
    private double totalFee;
    private String phoneNumber;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        Checkout.preload(getApplicationContext());

        // Initialize views
        tvStudentInfo = findViewById(R.id.tv_student_info);
        tvPaymentAmount = findViewById(R.id.tv_payment_amount);
        etPhoneNumber = findViewById(R.id.et_phone_number);
        etEmail = findViewById(R.id.et_email);
        btnPayNow = findViewById(R.id.btn_pay_now);

        // Get data from intent
        studentName = getIntent().getStringExtra("STUDENT_NAME");
        enrollmentNumber = getIntent().getStringExtra("ENROLLMENT_NUMBER");
        course = getIntent().getStringExtra("COURSE");
        totalFee = getIntent().getDoubleExtra("TOTAL_FEE", 0.0);

        // Display information
        tvStudentInfo.setText("Student Name : " + studentName + "\nEnrollment Number : " + enrollmentNumber);
        tvPaymentAmount.setText("Amount to Pay: ₹" + String.format("%.2f", totalFee));

        btnPayNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                phoneNumber = etPhoneNumber.getText().toString().trim();
                email = etEmail.getText().toString().trim();

                if (phoneNumber.isEmpty()) {
                    etPhoneNumber.setError("Enter phone number");
                    return;
                }
                if (email.isEmpty()) {
                    etEmail.setError("Enter email");
                    return;
                }

                startPayment();
            }
        });
    }

    private void startPayment() {
        Checkout checkout = new Checkout();
        checkout.setKeyID(BuildConfig.RAZORPAY_API_KEY);
        checkout.setImage(R.mipmap.ic_launcher);

        JSONObject options = new JSONObject();
        try {
            options.put("name", "College Name");
            options.put("description", "Fee Payment for " + studentName);
            options.put("currency", "INR");
            int amount = Math.round((float) (totalFee * 100));
            options.put("amount", amount);

            JSONObject prefill = new JSONObject();
            prefill.put("email", email);
            prefill.put("contact", phoneNumber);
            options.put("prefill", prefill);

            JSONObject theme = new JSONObject();
            theme.put("color", "#3F51B5");
            options.put("theme", theme);

            JSONObject notes = new JSONObject();
            notes.put("enrollment_number", enrollmentNumber);
            notes.put("student_name", studentName);
            options.put("notes", notes);

            checkout.open(PaymentActivity.this, options);

        } catch (JSONException e) {
            Log.e("PaymentActivity", "Error in starting Razorpay Checkout", e);
            CustomToast.showErrorToast(this, "Payment initialization failed!");
        }
    }

    @Override
    public void onPaymentSuccess(String razorpayPaymentId) {
        CustomToast.showSuccessToast(this,
                "Payment Successful! Payment ID: " + razorpayPaymentId);

        Log.d("PaymentActivity", "Payment Successful: " + razorpayPaymentId);

        // Send SMS Receipt
        sendSMSReceipt(razorpayPaymentId);

        // Send Email Receipt
        sendEmailReceipt(razorpayPaymentId);

        finish();
    }

    private void sendSMSReceipt(String paymentId) {
        // Check SMS permission
        if (SMSHelper.checkSMSPermission(this)) {
            // Permission already granted, send SMS
            String smsMessage = SMSHelper.generatePaymentReceiptSMS(
                    studentName, enrollmentNumber, totalFee, paymentId);
            SMSHelper.sendSMS(phoneNumber, smsMessage);
            CustomToast.showSuccessToast(this, "SMS receipt sent!");
        } else {
            // Request permission
            SMSHelper.requestSMSPermission(this);
        }
    }

    private void sendEmailReceipt(String paymentId) {
        String emailSubject = EmailHelper.generateReceiptSubject(enrollmentNumber);
        String emailBody = EmailHelper.generatePaymentReceiptEmail(
                studentName, enrollmentNumber, course, totalFee, paymentId);

        EmailHelper.sendEmailSendTo(this, email, emailSubject, emailBody);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 101) { // SMS_PERMISSION_CODE
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                CustomToast.showSuccessToast(this, "SMS permission granted!");
            } else {
                CustomToast.showErrorToast(this, "SMS permission denied!");
            }
        }
    }

    @Override
    public void onPaymentError(int code, String response) {
        CustomToast.showErrorToast(this, "Payment Failed: " + response);
        Log.e("PaymentActivity", "Payment Error: Code " + code + ", Response: " + response);
    }
}
