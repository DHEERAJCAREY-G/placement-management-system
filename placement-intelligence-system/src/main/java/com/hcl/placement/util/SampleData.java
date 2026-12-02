package com.hcl.placement.util;

import com.hcl.placement.model.Student;

import java.util.List;
import java.util.Set;

public final class SampleData {
    private SampleData() {}

    public static List<Student> students() {
        return List.of(
            new Student("S101", "Rahul", "CSE", 8.7, 90, 85, 88, 92,
                    Set.of("Java", "SQL", "Spring Boot")),
            new Student("S102", "Priya", "IT", 9.1, 95, 90, 91, 96,
                    Set.of("Java", "Python", "SQL", "Git", "Spring Boot")),
            new Student("S103", "Anil", "ECE", 7.2, 85, 70, 72, 88,
                    Set.of("Java", "SQL", "Git", "Python")),
            new Student("S104", "Neha", "CSE", 6.8, 90, 82, 80, 90,
                    Set.of("Java", "SQL", "Git")),
            new Student("S105", "Kiran", "IT", 8.2, 70, 68, 72, 80,
                    Set.of("Java", "HTML")),
            new Student("S106", "Arjun", "CSE", 7.8, 78, 76, 80, 84,
                    Set.of("Java", "SQL", "Git", "REST API")),
            new Student("S107", "Meena", "ECE", 8.0, 82, 79, 81, 90,
                    Set.of("Python", "SQL", "Git")),
            new Student("S108", "Vikram", "IT", 7.4, 78, 80, 76, 85,
                    Set.of("Java", "SQL"))
        );
    }
}
