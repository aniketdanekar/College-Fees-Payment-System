package com.example.collegefeepayment;

public class FeeModel {
    private String studentName;
    private String enrollmentNumber;
    private String course;
    private int semester;
    private double tuitionFee;
    private double libraryFee;
    private double examFee;
    private double labFee;
    private double totalFee;

    public FeeModel() {
    }

    public FeeModel(String studentName, String enrollmentNumber, String course, int semester) {
        this.studentName = studentName;
        this.enrollmentNumber = enrollmentNumber;
        this.course = course;
        this.semester = semester;
    }

    // Method to calculate fees based on course and semester
    public void FeesMethod() {
        // Base tuition fee calculation
        switch (course.toLowerCase()) {
            case "engineering":
            case "b.tech":
                tuitionFee = 50000;
                labFee = 5000;
                break;
            case "bca":
            case "mca":
                tuitionFee = 35000;
                labFee = 3000;
                break;
            case "bba":
            case "mba":
                tuitionFee = 40000;
                labFee = 2000;
                break;
            case "bsc":
            case "msc":
                tuitionFee = 25000;
                labFee = 3500;
                break;
            default:
                tuitionFee = 30000;
                labFee = 2000;
                break;
        }

        // Semester-based fee adjustments
        if (semester > 4) {
            tuitionFee += 5000; // Higher semester surcharge
        }

        // Standard fees
        libraryFee = 2000;
        examFee = 1500;

        // Calculate total fee
        totalFee = tuitionFee + libraryFee + examFee + labFee;
    }

    // Getters and Setters
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEnrollmentNumber() {
        return enrollmentNumber;
    }

    public void setEnrollmentNumber(String enrollmentNumber) {
        this.enrollmentNumber = enrollmentNumber;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public double getLibraryFee() {
        return libraryFee;
    }

    public double getExamFee() {
        return examFee;
    }

    public double getLabFee() {
        return labFee;
    }

    public double getTotalFee() {
        return totalFee;
    }
}
