package com.hcl.placement.service;

import com.hcl.placement.exception.DuplicateStudentException;
import com.hcl.placement.exception.StudentNotFoundException;
import com.hcl.placement.model.Student;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class StudentService {
    private final Map<String, Student> students = new LinkedHashMap<>();

    public void addStudent(Student student) {
        StudentValidator.validate(student);
        if (students.containsKey(student.getStudentId())) {
            throw new DuplicateStudentException("Student ID already exists: " + student.getStudentId());
        }
        students.put(student.getStudentId(), student);
    }

    public void removeStudent(String id) {
        if (students.remove(id) == null) {
            throw new StudentNotFoundException("No student found with ID: " + id);
        }
    }

    public Optional<Student> findStudent(String id) {
        return Optional.ofNullable(students.get(id));
    }

    public Collection<Student> getAllStudents() {
        return Collections.unmodifiableCollection(new ArrayList<>(students.values()));
    }

    public List<Student> searchByName(String name) {
        return students.values().stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}
