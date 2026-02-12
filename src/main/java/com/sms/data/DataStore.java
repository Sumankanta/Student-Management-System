package com.sms.data;

import com.sms.models.Student;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * DataStore - Contains predefined student data
 * Acts as an in-memory database
 */
public class DataStore {

    // Static list to store all students
    private static List<Student> students = new ArrayList<>();

    // Static block to initialize predefined data
    static {
        students.add(new Student(
            1001, 
            "John Doe", 
            85, 
            "Computer Science", 
            2022, 
            true, 
            Arrays.asList("Data Structures", "Algorithms", "Database Systems"),
            LocalDate.of(2003, 5, 15)
        ));

        students.add(new Student(
            1002, 
            "Jane Smith", 
            92, 
            "Computer Science", 
            2021, 
            true, 
            Arrays.asList("Machine Learning", "AI", "Deep Learning"),
            LocalDate.of(2002, 8, 22)
        ));

        students.add(new Student(
            1003, 
            "Mike Johnson", 
            78, 
            "Electrical Engineering", 
            2023, 
            true, 
            Arrays.asList("Circuit Design", "Digital Electronics", "Power Systems"),
            LocalDate.of(2004, 3, 10)
        ));

        students.add(new Student(
            1004, 
            "Emily Davis", 
            88, 
            "Computer Science", 
            2022, 
            false, 
            Arrays.asList("Software Engineering", "Web Development"),
            LocalDate.of(2003, 11, 30)
        ));

        students.add(new Student(
            1005, 
            "David Wilson", 
            95, 
            "Mechanical Engineering", 
            2021, 
            true, 
            Arrays.asList("Thermodynamics", "Fluid Mechanics", "Machine Design"),
            LocalDate.of(2002, 1, 18)
        ));

        students.add(new Student(
            1006, 
            "Sarah Brown", 
            82, 
            "Computer Science", 
            2023, 
            true, 
            Arrays.asList("Operating Systems", "Computer Networks", "Cybersecurity"),
            LocalDate.of(2004, 7, 5)
        ));

        students.add(new Student(
            1007, 
            "Tom Anderson", 
            70, 
            "Civil Engineering", 
            2022, 
            false, 
            Arrays.asList("Structural Analysis", "Construction Management"),
            LocalDate.of(2003, 9, 25)
        ));

        students.add(new Student(
            1008, 
            "Lisa Martinez", 
            90, 
            "Electrical Engineering", 
            2021, 
            true, 
            Arrays.asList("Signal Processing", "Communication Systems", "VLSI Design"),
            LocalDate.of(2002, 12, 8)
        ));
    }

    // Getter for students list
    public static List<Student> getStudents() {
        return students;
    }

    // Method to get next available student ID
    public static int getNextStudentId() {
        return students.stream()
                .mapToInt(Student::getStudentId)
                .max()
                .orElse(1000) + 1;
    }
}
