package com.hcl.placement.model;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public final class Student {
    private final String studentId;
    private final String name;
    private final String department;
    private final double cgpa;
    private final double codingScore;
    private final double aptitudeScore;
    private final double interviewScore;
    private final double attendance;
    private final Set<String> technicalSkills;

    public Student(String studentId, String name, String department, double cgpa,
                   double codingScore, double aptitudeScore, double interviewScore,
                   double attendance, Set<String> technicalSkills) {
        this.studentId = Objects.requireNonNull(studentId);
        this.name = Objects.requireNonNull(name);
        this.department = Objects.requireNonNull(department);
        this.cgpa = cgpa;
        this.codingScore = codingScore;
        this.aptitudeScore = aptitudeScore;
        this.interviewScore = interviewScore;
        this.attendance = attendance;
        this.technicalSkills = Collections.unmodifiableSet(new LinkedHashSet<>(technicalSkills));
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getCgpa() { return cgpa; }
    public double getCodingScore() { return codingScore; }
    public double getAptitudeScore() { return aptitudeScore; }
    public double getInterviewScore() { return interviewScore; }
    public double getAttendance() { return attendance; }
    public Set<String> getTechnicalSkills() { return technicalSkills; }

    public double getOverallScore() {
        return codingScore * 0.40 + aptitudeScore * 0.25 + interviewScore * 0.25 + attendance * 0.10;
    }

    @Override
    public String toString() {
        return String.format("%-6s %-18s %-8s CGPA: %.2f | Coding: %.1f | Aptitude: %.1f | Interview: %.1f | Attendance: %.1f | Overall: %.2f | Skills: %s",
                studentId, name, department, cgpa, codingScore, aptitudeScore, interviewScore,
                attendance, getOverallScore(), String.join(", ", technicalSkills));
    }
}
