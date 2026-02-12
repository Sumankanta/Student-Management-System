package com.sms.service;

import com.sms.models.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for StudentServiceImpl
 */
class StudentServiceImplTest {

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentService = new StudentServiceImpl();
    }

    @Test
    void testAddAndFindStudent() {
        Student s = studentService.addStudent("Test", 80, "TestMajor");
        assertNotNull(s);
        assertTrue(studentService.findStudentById(s.getStudentId()).isPresent());
    }

    @Test
    void testAddStudent_InvalidName() {
        Exception e = assertThrows(IllegalArgumentException.class, () ->
                studentService.addStudent("", 75, "CS"));
        assertEquals("Student name cannot be null or empty", e.getMessage());
    }

    @Test
    void testAddStudent_InvalidGrade() {
        Exception e = assertThrows(IllegalArgumentException.class, () ->
                studentService.addStudent("John", 120, "CS"));
        assertEquals("Grade must be between 0 and 100", e.getMessage());
    }

    @Test
    void testUpdateStudentGrade_Valid() {
        Student s = studentService.addStudent("Amit", 70, "CS");
        Optional<Student> updated = studentService.updateStudentGrade(s.getStudentId(), 90);
        assertTrue(updated.isPresent());
        assertEquals(90, updated.get().getGrade());
    }

    @Test
    void testUpdateStudentGrade_InvalidGrade() {
        Student s = studentService.addStudent("Sara", 85, "IT");
        assertThrows(IllegalArgumentException.class, () ->
                studentService.updateStudentGrade(s.getStudentId(), 150));
    }

    @Test
    void testDeleteStudent() {
        Student s = studentService.addStudent("DeleteMe", 65, "IT");
        boolean deleted = studentService.deleteStudent(s.getStudentId());
        assertTrue(deleted);
        assertTrue(studentService.findStudentById(s.getStudentId()).isEmpty());
    }

    @Test
    void testGetAllStudents_NotEmpty() {
        studentService.addStudent("Alice", 85, "CS");
        studentService.addStudent("Bob", 90, "CS");
        List<Student> all = studentService.getAllStudents();
        assertFalse(all.isEmpty());
    }

    @Test
    void testGetStudentsByMajor() {
        studentService.addStudent("John", 85, "Mechanical Engineering");
        studentService.addStudent("Jane", 75, "Computer Science");
        List<Student> csStudents = studentService.getStudentsByMajor("Computer Science");
        assertTrue(csStudents.stream().allMatch(s -> s.getMajor().equalsIgnoreCase("Computer Science")));
    }

    @Test
    void testGetTopNStudents() {
        studentService.addStudent("A", 50, "CS");
        studentService.addStudent("B", 90, "CS");
        studentService.addStudent("C", 70, "CS");

        List<Student> top2 = studentService.getTopNStudents(2);
        assertEquals(2, top2.size());
        assertTrue(top2.get(0).getGrade() >= top2.get(1).getGrade());
    }

    @Test
    void testAverageGradeCalculation() {
        studentService.addStudent("John", 80, "CS");
        studentService.addStudent("Jane", 90, "CS");
        double avg = studentService.getAverageGrade();
        assertTrue(avg >= 80 && avg <= 90);
    }

    @Test
    void testCountStudentsByMajor() {
        studentService.addStudent("A", 70, "CS");
        studentService.addStudent("B", 80, "CS");
        studentService.addStudent("C", 75, "IT");

        long csCount = studentService.countStudentsByMajor("CS");
        assertEquals(2, csCount);
    }

    @Test
    void testGetStudentsAboveGrade() {
        studentService.addStudent("A", 60, "CS");
        studentService.addStudent("B", 85, "CS");
        studentService.addStudent("C", 90, "CS");

        List<Student> result = studentService.getStudentsAboveGrade(80);
        assertTrue(result.stream().allMatch(s -> s.getGrade() >= 80));
    }
}
