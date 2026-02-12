package com.sms.dataop;

import com.sms.data.DataStore;
import com.sms.models.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

/**
 * DatabaseOperationImpl - Handles CRUD operations for students
 * Uses DataStore as the underlying in-memory database.
 */
public class DatabaseOperationImpl implements DatabaseOperation {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseOperationImpl.class);
    private final List<Student> students;

    public DatabaseOperationImpl() {
        this.students = DataStore.getStudents();
        logger.info("DatabaseOperationImpl initialized with {} students", students.size());
    }

    @Override
    public Student addStudent(Student student) {
        if (student == null) {
            logger.error("Attempted to add null student");
            throw new IllegalArgumentException("Student cannot be null");
        }

        int newId = DataStore.getNextStudentId();
        student.setStudentId(newId);
        students.add(student);

        logger.info("Student added successfully with ID: {}", newId);
        return student;
    }

    @Override
    public List<Student> getAllStudents() {
        logger.debug("Fetching all students");
        return new ArrayList<>(students);
    }

    @Override
    public Optional<Student> findStudentById(int id) {
        logger.debug("Searching for student with ID: {}", id);
        return students.stream()
                .filter(s -> s.getStudentId() == id)
                .findFirst();
    }

    @Override
    public Optional<Student> updateStudentGrade(int id, int newGrade) {
        logger.debug("Updating grade for student ID: {}", id);

        Optional<Student> studentOpt = findStudentById(id);
        studentOpt.ifPresent(s -> {
            s.setGrade(newGrade);
            logger.info("Updated student ID {} grade to {}", id, newGrade);
        });

        return studentOpt;
    }

    @Override
    public boolean deleteStudent(int id) {
        logger.debug("Deleting student with ID: {}", id);
        boolean removed = students.removeIf(s -> s.getStudentId() == id);
        if (removed) {
            logger.info("Student with ID {} deleted successfully", id);
        } else {
            logger.warn("No student found with ID {}", id);
        }
        return removed;
    }

    @Override
    public List<String> getStudentNamesByMajor(String major) {
        logger.debug("Fetching student names by major: {}", major);
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .map(Student::getName)
                .collect(Collectors.toList());
    }

    @Override
    public boolean areAllStudentsPassing(int passingGrade) {
        logger.debug("Checking if all students have grade >= {}", passingGrade);
        return students.stream().allMatch(s -> s.getGrade() >= passingGrade);
    }

    @Override
    public Optional<Student> getAnyStudentInMajor(String major) {
        logger.debug("Fetching any student in major: {}", major);
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .findAny();
    }
}
