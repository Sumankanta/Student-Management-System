package com.sms.dataop;

import com.sms.models.Student;
import java.util.List;
import java.util.Optional;

public interface DatabaseOperation {
    Student addStudent(Student student);
    List<Student> getAllStudents();
    Optional<Student> findStudentById(int id);
    Optional<Student> updateStudentGrade(int id, int newGrade);
    boolean deleteStudent(int id);
    List<String> getStudentNamesByMajor(String major);
    boolean areAllStudentsPassing(int passingGrade);
    Optional<Student> getAnyStudentInMajor(String major);
}
