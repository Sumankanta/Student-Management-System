package com.sms.main;

import com.sms.models.Student;
import com.sms.service.StudentService;
import com.sms.service.StudentServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {

    private static final StudentService service = new StudentServiceImpl();
    private static final Scanner sc = new Scanner(System.in);
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        logger.info("📘 Application started");

        System.out.println("=======================================");
        System.out.println("      🎓 Student Management System     ");
        System.out.println("=======================================");

        boolean running = true;

        while (running) {
            try {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Add Student");
                System.out.println("2. Update Student Grade");
                System.out.println("3. Delete Student");
                System.out.println("4. Find Student by ID");
                System.out.println("5. View All Students");
                System.out.println("6. Get Students by Major");
                System.out.println("7. Get Top N Students");
                System.out.println("8. Calculate Average Grade");
                System.out.println("9. Exit");
                System.out.print("Enter your choice: ");

                int choice = getIntInput();

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> updateStudent();
                    case 3 -> deleteStudent();
                    case 4 -> findStudentById();
                    case 5 -> viewAllStudents();
                    case 6 -> getStudentsByMajor();
                    case 7 -> getTopStudents();
                    case 8 -> calculateAverageGrade();
                    case 9 -> {
                        running = false;
                        logger.info("Application terminated by user");
                        System.out.println("Exiting... 👋");
                    }
                    default -> {
                        System.out.println("❌ Invalid choice! Please try again.");
                        logger.warn("User entered invalid menu choice: {}", choice);
                    }
                }

            } catch (IllegalArgumentException e) {
                System.out.println("⚠️ Input Error: " + e.getMessage());
                logger.warn("Invalid input detected: {}", e.getMessage());
            } catch (Exception e) {
                System.out.println("❌ Unexpected error: " + e.getMessage());
                logger.error("Unexpected error occurred", e);
            }
        }

        sc.close();
    }

    // ---------------- Helper Methods ----------------

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter grade (0–100): ");
        int grade = getIntInput();

        System.out.print("Enter major: ");
        String major = sc.nextLine();

        try {
            Student s = service.addStudent(name, grade, major);
            System.out.println("✅ Student added successfully: " + s);
            logger.info("Student added successfully: {}", s);
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Could not add student: " + e.getMessage());
            logger.warn("Failed to add student: {}", e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Unexpected error while adding student.");
            logger.error("Error while adding student", e);
        }
    }

    private static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = getIntInput();

        System.out.print("Enter new grade: ");
        int grade = getIntInput();

        try {
            Optional<Student> updated = service.updateStudentGrade(id, grade);
            if (updated.isPresent()) {
                System.out.println("✅ Student updated successfully: " + updated.get());
                logger.info("Student updated successfully: {}", updated.get());
            } else {
                System.out.println("⚠️ Student not found with ID: " + id);
                logger.warn("Attempted to update non-existent student ID: {}", id);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ " + e.getMessage());
            logger.warn("Invalid update request: {}", e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error while updating student.");
            logger.error("Unexpected error while updating student ID: {}", id, e);
        }
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = getIntInput();

        try {
            boolean deleted = service.deleteStudent(id);
            if (deleted) {
                System.out.println("🗑️ Student deleted successfully!");
                logger.info("Student deleted successfully: ID={}", id);
            } else {
                System.out.println("⚠️ Student not found!");
                logger.warn("Failed delete attempt for non-existent student ID={}", id);
            }
        } catch (Exception e) {
            System.out.println("❌ Error while deleting student.");
            logger.error("Error deleting student ID={}", id, e);
        }
    }

    private static void findStudentById() {
        System.out.print("Enter student ID: ");
        int id = getIntInput();

        try {
            Optional<Student> s = service.findStudentById(id);
            s.ifPresentOrElse(
                    student -> {
                        System.out.println("🎯 Found: " + student);
                        logger.info("Student found: {}", student);
                    },
                    () -> {
                        System.out.println("⚠️ Student not found!");
                        logger.warn("Student not found with ID={}", id);
                    }
            );
        } catch (Exception e) {
            System.out.println("❌ Error while finding student.");
            logger.error("Error finding student ID={}", id, e);
        }
    }

    private static void viewAllStudents() {
        try {
            List<Student> students = service.getAllStudents();
            if (students.isEmpty()) {
                System.out.println("⚠️ No students found.");
                logger.info("No students found in the system.");
            } else {
                System.out.println("\n--- All Students ---");
                students.forEach(System.out::println);
                logger.info("Displayed {} students", students.size());
            }
        } catch (Exception e) {
            System.out.println("❌ Error while viewing all students.");
            logger.error("Error fetching all students", e);
        }
    }

    private static void getStudentsByMajor() {
        System.out.print("Enter major: ");
        String major = sc.nextLine();

        try {
            List<Student> students = service.getStudentsByMajor(major);
            if (students.isEmpty()) {
                System.out.println("⚠️ No students found for major: " + major);
                logger.info("No students found for major: {}", major);
            } else {
                System.out.println("\n--- Students in " + major + " ---");
                students.forEach(System.out::println);
                logger.info("Displayed {} students for major: {}", students.size(), major);
            }
        } catch (Exception e) {
            System.out.println("❌ Error while fetching students by major.");
            logger.error("Error fetching students by major: {}", major, e);
        }
    }

    private static void getTopStudents() {
        System.out.print("Enter number of top students: ");
        int n = getIntInput();

        try {
            List<Student> top = service.getTopNStudents(n);
            if (top.isEmpty()) {
                System.out.println("⚠️ No students available.");
                logger.info("No students available for top N list.");
            } else {
                System.out.println("\n🏆 Top " + n + " Students:");
                top.forEach(s -> System.out.println(s.getName() + " - Grade: " + s.getGrade()));
                logger.info("Displayed top {} students.", n);
            }
        } catch (Exception e) {
            System.out.println("❌ Error while fetching top students.");
            logger.error("Error fetching top {} students", n, e);
        }
    }

    private static void calculateAverageGrade() {
        try {
            double avg = service.getAverageGrade();
            System.out.printf("📊 Average Grade: %.2f%n", avg);
            logger.info("Average grade calculated: {}", avg);
        } catch (Exception e) {
            System.out.println("❌ Error calculating average grade.");
            logger.error("Error calculating average grade", e);
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                String input = sc.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid input! Enter a number: ");
                logger.warn("Invalid numeric input entered.");
            }
        }
    }
}
