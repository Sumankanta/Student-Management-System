package com.sms.service;

import com.sms.dataop.DatabaseOperation;
import com.sms.dataop.DatabaseOperationImpl;
import com.sms.models.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * StudentServiceImpl - Implementation of StudentService interface
 * Contains business logic and delegates data operations to DatabaseOperation
 */
public class StudentServiceImpl implements StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentServiceImpl.class);
    private final DatabaseOperation databaseOperation;

    // Default constructor
    public StudentServiceImpl() {
        this.databaseOperation = new DatabaseOperationImpl();
        logger.info("StudentServiceImpl initialized with default DatabaseOperationImpl");
    }

    // Constructor for dependency injection (e.g., testing)
    public StudentServiceImpl(DatabaseOperation databaseOperation) {
        this.databaseOperation = databaseOperation;
        logger.info("StudentServiceImpl initialized with custom DatabaseOperation");
    }

    @Override
    public Student addStudent(String name, int grade, String major) {
        logger.info("Service: Adding new student - Name: {}, Grade: {}, Major: {}", name, grade, major);

        // Validation
        if (name == null || name.trim().isEmpty()) {
            logger.error("Invalid student name provided");
            throw new IllegalArgumentException("Student name cannot be null or empty");
        }

        if (grade < 0 || grade > 100) {
            logger.error("Invalid grade: {}", grade);
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }

        // Build Student
        Student student = new Student();
        student.setName(name.trim());
        student.setGrade(grade);
        student.setMajor(major != null ? major.trim() : "Unknown");
        student.setEnrollmentYear(LocalDate.now().getYear());
        student.setFullTime(true);
        student.setCourses(new ArrayList<>());
        student.setDateOfBirth(LocalDate.of(2000, 1, 1)); // Default DOB

        return databaseOperation.addStudent(student);
    }

    @Override
    public List<Student> getAllStudents() {
        logger.info("Service: Retrieving all students");
        return databaseOperation.getAllStudents();
    }

    @Override
    public Optional<Student> findStudentById(int id) {
        logger.info("Service: Finding student by ID: {}", id);
        return databaseOperation.findStudentById(id);
    }

    @Override
    public Optional<Student> updateStudentGrade(int id, int newGrade) {
        logger.info("Service: Updating grade for student ID: {}", id);

        if (newGrade < 0 || newGrade > 100) {
            logger.error("Invalid grade: {}", newGrade);
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }

        return databaseOperation.updateStudentGrade(id, newGrade);
    }

    @Override
    public boolean deleteStudent(int id) {
        logger.info("Service: Deleting student with ID: {}", id);
        return databaseOperation.deleteStudent(id);
    }

    @Override
    public List<String> getStudentNamesByMajor(String major) {
        logger.info("Service: Getting student names by major: {}", major);
        return databaseOperation.getStudentNamesByMajor(major);
    }

    @Override
    public boolean areAllStudentsPassing(int passingGrade) {
        logger.info("Service: Checking if all students are passing with grade: {}", passingGrade);
        return databaseOperation.areAllStudentsPassing(passingGrade);
    }

    @Override
    public Optional<Student> getAnyStudentInMajor(String major) {
        logger.info("Service: Getting any student in major: {}", major);
        return databaseOperation.getAnyStudentInMajor(major);
    }

    @Override
    public List<Student> getStudentsAboveGrade(int minGrade) {
        logger.info("Service: Getting students with grade >= {}", minGrade);
        return databaseOperation.getAllStudents().stream()
                .filter(s -> s.getGrade() >= minGrade)
                .collect(Collectors.toList());
    }

    @Override
    public double getAverageGrade() {
        logger.info("Service: Calculating average grade");
        return databaseOperation.getAllStudents().stream()
                .mapToInt(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    /**
     * ✅ Fixed Implementation
     * Fetches all students by major (case-insensitive)
     */
    @Override
    public List<Student> getStudentsByMajor(String major) {
        logger.info("Service: Getting students by major: {}", major);

        if (major == null || major.trim().isEmpty()) {
            logger.warn("Major is null or empty; returning empty list");
            return new ArrayList<>();
        }

        return databaseOperation.getAllStudents().stream()
                .filter(s -> s.getMajor() != null && s.getMajor().equalsIgnoreCase(major.trim()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Student> getTopNStudents(int n) {
        logger.info("Service: Getting top {} students", n);

        return databaseOperation.getAllStudents().stream()
                .sorted(Comparator.comparingInt(Student::getGrade).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    @Override
    public long countStudentsByMajor(String major) {
        logger.info("Service: Counting students in major: {}", major);
        return databaseOperation.getAllStudents().stream()
                .filter(s -> s.getMajor() != null && s.getMajor().equalsIgnoreCase(major))
                .count();
    }
}
