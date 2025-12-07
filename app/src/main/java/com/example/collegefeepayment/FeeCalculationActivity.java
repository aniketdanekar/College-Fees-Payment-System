package com.example.collegefeepayment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FeeCalculationActivity extends AppCompatActivity {

    private EditText etStudentName, etEnrollmentNumber, etSemester;
    private Spinner spinnerCourse;
    private Button btnCalculate, btnProceedPayment;
    private TextView tvFeeBreakdown, tvTotalFee;
    private FeeModel feeModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fee_calculation);

        // Initialize views
        etStudentName = findViewById(R.id.et_student_name);
        etEnrollmentNumber = findViewById(R.id.et_enrollment_number);
        etSemester = findViewById(R.id.et_semester);
        spinnerCourse = findViewById(R.id.spinner_course);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnProceedPayment = findViewById(R.id.btn_proceed_payment);
        tvFeeBreakdown = findViewById(R.id.tv_fee_breakdown);
        tvTotalFee = findViewById(R.id.tv_total_fee);

        // Setup course spinner
        String[] courses = {"Select Course", "Engineering", "B.Tech", "BCA", "MCA", "BBA", "MBA", "BSc", "MSc"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, courses);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourse.setAdapter(adapter);

        // Calculate button click
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFees();
            }
        });

        // Proceed to payment button click
        btnProceedPayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (feeModel != null && feeModel.getTotalFee() > 0) {
                    Intent intent = new Intent(FeeCalculationActivity.this, PaymentActivity.class);
                    intent.putExtra("STUDENT_NAME", feeModel.getStudentName());
                    intent.putExtra("ENROLLMENT_NUMBER", feeModel.getEnrollmentNumber());
                    intent.putExtra("COURSE", feeModel.getCourse()); // Add this line
                    intent.putExtra("TOTAL_FEE", feeModel.getTotalFee());
                    startActivity(intent);
                } else {
                    CustomToast.showErrorToast(FeeCalculationActivity.this, "Please calculate fees first!");
                }
            }
        });
    }

    private void calculateFees() {
        String studentName = etStudentName.getText().toString().trim();
        String enrollmentNumber = etEnrollmentNumber.getText().toString().trim();
        String course = spinnerCourse.getSelectedItem().toString();
        String semesterStr = etSemester.getText().toString().trim();

        // Validation
        if (studentName.isEmpty()) {
            etStudentName.setError("Enter student name");
            return;
        }
        if (enrollmentNumber.isEmpty()) {
            etEnrollmentNumber.setError("Enter enrollment number");
            return;
        }
        if (course.equals("Select Course")) {
            CustomToast.showErrorToast(this, "Please select a course");
            return;
        }
        if (semesterStr.isEmpty()) {
            etSemester.setError("Enter semester");
            return;
        }

        int semester = Integer.parseInt(semesterStr);

        // Create fee model and calculate
        feeModel = new FeeModel(studentName, enrollmentNumber, course, semester);
        feeModel.FeesMethod(); // Call the FeesMethod() for calculation

        // Display fee breakdown
        String breakdown = "Fee Breakdown:\n\n" +
                "Tuition Fee: ₹" + String.format("%.2f", feeModel.getTuitionFee()) + "\n" +
                "Library Fee: ₹" + String.format("%.2f", feeModel.getLibraryFee()) + "\n" +
                "Examination Fee: ₹" + String.format("%.2f", feeModel.getExamFee()) + "\n" +
                "Laboratory Fee: ₹" + String.format("%.2f", feeModel.getLabFee()) + "\n";

        tvFeeBreakdown.setText(breakdown);
        tvTotalFee.setText("Total Fee: ₹" + String.format("%.2f", feeModel.getTotalFee()));

        btnProceedPayment.setVisibility(View.VISIBLE);

        CustomToast.showSuccessToast(this, "Fee calculated successfully!");
    }
}
