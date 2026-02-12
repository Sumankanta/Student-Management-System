package com.sms.models;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * Student Model - Represents a student entity with all necessary attributes
 */
public class Student {
    private int studentId;
    private String name;
    private int grade;
    private String major;
    private int enrollmentYear;
    private boolean isFullTime;
    private List<String> courses;
    private LocalDate dateOfBirth;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(int studentId, String name, int grade, String major, 
                   int enrollmentYear, boolean isFullTime, List<String> courses, 
                   LocalDate dateOfBirth) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
        this.major = major;
        this.enrollmentYear = enrollmentYear;
        this.isFullTime = isFullTime;
        this.courses = courses;
        this.dateOfBirth = dateOfBirth;
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    public boolean isFullTime() {
        return isFullTime;
    }

    public void setFullTime(boolean fullTime) {
        isFullTime = fullTime;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return studentId == student.studentId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", grade=" + grade +
                ", major='" + major + '\'' +
                ", enrollmentYear=" + enrollmentYear +
                ", isFullTime=" + isFullTime +
                ", courses=" + courses +
                ", dateOfBirth=" + dateOfBirth +
                '}'; 
    }
}
