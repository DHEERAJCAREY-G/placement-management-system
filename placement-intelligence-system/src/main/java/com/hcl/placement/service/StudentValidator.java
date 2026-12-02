package com.hcl.placement.service;

import com.hcl.placement.exception.InvalidStudentDataException;
import com.hcl.placement.model.Student;

public final class StudentValidator {
    private StudentValidator() {}

    public static void validate(Student s) {
        if (isBlank(s.getStudentId())) throw new InvalidStudentDataException("Student ID is required.");
        if (isBlank(s.getName())) throw new InvalidStudentDataException("Student name is required.");
        if (isBlank(s.getDepartment())) throw new InvalidStudentDataException("Department is required.");
        if (Double.isNaN(s.getCgpa()) || s.getCgpa() < 0 || s.getCgpa() > 10)
            throw new InvalidStudentDataException("CGPA must be between 0 and 10.");
        validateScore(s.getCodingScore(), "Coding score");
        validateScore(s.getAptitudeScore(), "Aptitude score");
        validateScore(s.getInterviewScore(), "Interview score");
        validateScore(s.getAttendance(), "Attendance");
        if (s.getTechnicalSkills() == null || s.getTechnicalSkills().isEmpty())
            throw new InvalidStudentDataException("At least one technical skill is required.");
        if (s.getTechnicalSkills().stream().anyMatch(StudentValidator::isBlank))
            throw new InvalidStudentDataException("Technical skill names cannot be blank.");
    }

    private static void validateScore(double value, String field) {
        if (Double.isNaN(value) || value < 0 || value > 100)
            throw new InvalidStudentDataException(field + " must be between 0 and 100.");
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
