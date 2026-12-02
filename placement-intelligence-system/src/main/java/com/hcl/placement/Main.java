package com.hcl.placement;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

import com.hcl.placement.exception.InvalidStudentDataException;
import com.hcl.placement.exception.StudentNotFoundException;
import com.hcl.placement.model.DepartmentStats;
import com.hcl.placement.model.ReadinessStatus;
import com.hcl.placement.model.SkillGapReport;
import com.hcl.placement.model.Student;
import com.hcl.placement.policy.PlacementPolicy;
import com.hcl.placement.policy.StandardPlacementPolicy;
import com.hcl.placement.service.AnalyticsService;
import com.hcl.placement.service.SkillGapService;
import com.hcl.placement.service.StudentService;
import com.hcl.placement.util.SampleData;

public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final StudentService studentService = new StudentService();
    private final PlacementPolicy placementPolicy = new StandardPlacementPolicy();
    private final AnalyticsService analyticsService = new AnalyticsService(placementPolicy);
    private final SkillGapService skillGapService = new SkillGapService();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        loadSampleData();
        System.out.println("\n===============================================");
        System.out.println("       PLACEMENT INTELLIGENCE SYSTEM");
        System.out.println("===============================================");
        System.out.println("Report Date: " + LocalDate.now());

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> removeStudent();
                    case "3" -> searchStudent();
                    case "4" -> displayStudents();
                    case "5" -> ranking();
                    case "6" -> readiness();
                    case "7" -> analytics();
                    case "8" -> skillGapAnalysis();
                    case "9" -> {
                        System.out.println("Thank you for using Placement Intelligence System.");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Enter 1-9.");
                }
            } catch (InvalidStudentDataException | StudentNotFoundException | IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("ERROR: Invalid input. Please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Search Student");
        System.out.println("4. Display All Students");
        System.out.println("5. Student Ranking / Top 5");
        System.out.println("6. Placement Readiness");
        System.out.println("7. Placement Analytics");
        System.out.println("8. Skill Gap Analysis");
        System.out.println("9. Exit");
        System.out.print("Enter choice: ");
    }

    private void loadSampleData() {
        SampleData.students().forEach(studentService::addStudent);
    }

    private void addStudent() {
        System.out.println("\n--- Add Student ---");
        String id = prompt("Student ID: ");
        String name = prompt("Name: ");
        String department = prompt("Department: ");
        double cgpa = number("CGPA (0-10): ");
        double coding = number("Coding Score (0-100): ");
        double aptitude = number("Aptitude Score (0-100): ");
        double interview = number("Interview Score (0-100): ");
        double attendance = number("Attendance (0-100): ");
        Set<String> skills = readSkills();

        Student student = new Student(id, name, department, cgpa, coding, aptitude, interview, attendance, skills);
        studentService.addStudent(student);
        System.out.println("Student added successfully.");
    }

    private void removeStudent() {
        String id = prompt("Enter Student ID to remove: ");
        studentService.removeStudent(id);
        System.out.println("Student removed successfully.");
    }

    private void searchStudent() {
        String id = prompt("Enter Student ID: ");
        studentService.findStudent(id).ifPresentOrElse(
                this::printStudentDetails,
                () -> System.out.println("No student found with ID: " + id));
    }

    private void displayStudents() {
        System.out.println("\n--- All Students ---");
        studentService.getAllStudents().forEach(System.out::println);
    }

    private void ranking() {
        System.out.println("\n--- Student Ranking ---");
        int rank = 1;
        for (Student student : analyticsService.topStudents(studentService.getAllStudents(), 5)) {
            System.out.printf("%d. %-18s %-6s Overall Score: %.2f%n",
                    rank++, student.getName(), student.getStudentId(), student.getOverallScore());
        }
    }

    private void readiness() {
        String id = prompt("Enter Student ID: ");
        studentService.findStudent(id).ifPresentOrElse(student -> {
            ReadinessStatus status = placementPolicy.evaluate(student);
            System.out.println("\nStudent: " + student.getName());
            System.out.println("Overall Score: " + String.format("%.2f", student.getOverallScore()));
            System.out.println("Eligibility: " + (placementPolicy.isEligible(student) ? "ELIGIBLE" : "NOT ELIGIBLE"));
            System.out.println("Readiness: " + status);
            if (student.getCgpa() >= 7.0 && student.getCgpa() < 7.5) {
                System.out.println("Policy exception check: Coding >= 80 AND Skills >= 3 required.");
            }
        }, () -> System.out.println("No student found with ID: " + id));
    }

    private void analytics() {
        System.out.println("\n--- Placement Analytics ---");
        System.out.println("Best-performing department: " + analyticsService.bestDepartment(studentService.getAllStudents()));

        System.out.println("\nDepartment statistics:");
        for (DepartmentStats stats : analyticsService.departmentStats(studentService.getAllStudents()).values()) {
            System.out.printf("%-8s Students: %-2d Avg Coding: %.2f Avg Overall: %.2f%n",
                    stats.department(), stats.studentCount(), stats.averageCodingScore(), stats.averageOverallScore());
        }

        System.out.println("\nMost common technical skills:");
        analyticsService.mostCommonSkills(studentService.getAllStudents()).forEach(
                (skill, count) -> System.out.println("  " + skill + " -> " + count));

        System.out.println("\nStudents with most skills:");
        analyticsService.studentsWithMostSkills(studentService.getAllStudents()).stream()
                .limit(5)
                .forEach(s -> System.out.println("  " + s.getName() + " -> " + s.getTechnicalSkills().size() + " skills"));

        System.out.println("\nStudents requiring improvement:");
        List<Student> improvement = analyticsService.studentsNeedingImprovement(studentService.getAllStudents());
        if (improvement.isEmpty()) System.out.println("  None");
        else improvement.forEach(s -> System.out.printf("  %s -> %.2f%n", s.getName(), s.getOverallScore()));
    }

    private void skillGapAnalysis() {
        String id = prompt("Enter Student ID: ");
        Student student = studentService.findStudent(id)
                .orElseThrow(() -> new StudentNotFoundException("No student found with ID: " + id));

        List<String> roles = List.copyOf(skillGapService.getRoles());
        System.out.println("Available roles:");
        for (int i = 0; i < roles.size(); i++) System.out.println((i + 1) + ". " + roles.get(i));
        int choice = (int) number("Select role: ");
        if (choice < 1 || choice > roles.size()) throw new IllegalArgumentException("Invalid role selection.");

        SkillGapReport report = skillGapService.analyze(student, roles.get(choice - 1));
        System.out.println("\n--- Skill Gap Report ---");
        System.out.println("Student: " + report.studentName());
        System.out.println("Target Role: " + report.targetRole());
        System.out.println("Skills Present: " + report.presentSkills());
        System.out.println("Missing Skills: " + (report.missingSkills().isEmpty() ? "None" : report.missingSkills()));
        if (report.missingSkills().isEmpty()) {
            System.out.println("Recommendation: Excellent skill match for this role.");
        } else {
            System.out.println("Recommendation: Focus on " + String.join(", ", report.missingSkills()) + ".");
        }
    }

    private void printStudentDetails(Student s) {
        System.out.println("\n" + s);
        System.out.println("Placement Status: " + placementPolicy.evaluate(s));
    }

    private Set<String> readSkills() {
        String raw = prompt("Technical skills (comma-separated): ");
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private double number(String message) {
        return Double.parseDouble(prompt(message));
    }
}
