package com.sms.service;

import com.sms.models.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    Student addStudent(String name, int grade, String major);
    Optional<Student> updateStudentGrade(int id, int newGrade);
    boolean deleteStudent(int id);
    Optional<Student> findStudentById(int id);
    List<Student> getAllStudents();
    List<Student> getTopNStudents(int n);

    List<String> getStudentNamesByMajor(String major);

    boolean areAllStudentsPassing(int passingGrade);

    Optional<Student> getAnyStudentInMajor(String major);

    List<Student> getStudentsAboveGrade(int minGrade);

    double getAverageGrade();

    // 🔹 Add this new method
    List<Student> getStudentsByMajor(String major);

    long countStudentsByMajor(String major);
}
