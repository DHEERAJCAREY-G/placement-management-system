package com.hcl.placement.service;

import com.hcl.placement.model.DepartmentStats;
import com.hcl.placement.model.ReadinessStatus;
import com.hcl.placement.model.Student;
import com.hcl.placement.policy.PlacementPolicy;

import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnalyticsService {
    private final PlacementPolicy policy;

    public AnalyticsService(PlacementPolicy policy) {
        this.policy = policy;
    }

    public List<Student> topStudents(Collection<Student> students, int limit) {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getOverallScore).reversed())
                .limit(limit)
                .toList();
    }

    public Map<String, DepartmentStats> departmentStats(Collection<Student> students) {
        return students.stream().collect(Collectors.groupingBy(
                Student::getDepartment,
                LinkedHashMap::new,
                Collectors.collectingAndThen(Collectors.toList(), list -> new DepartmentStats(
                        list.get(0).getDepartment(),
                        list.stream().mapToDouble(Student::getCodingScore).average().orElse(0),
                        list.stream().mapToDouble(Student::getOverallScore).average().orElse(0),
                        list.size()))));
    }

    public String bestDepartment(Collection<Student> students) {
        return departmentStats(students).values().stream()
                .max(Comparator.comparingDouble(DepartmentStats::averageOverallScore))
                .map(DepartmentStats::department)
                .orElse("No data");
    }

    public Map<String, Long> mostCommonSkills(Collection<Student> students) {
        return students.stream()
                .flatMap(s -> s.getTechnicalSkills().stream())
                .map(String::toLowerCase)
                .collect(Collectors.groupingBy(skill -> skill, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                        (a, b) -> a, LinkedHashMap::new));
    }

    public List<Student> studentsNeedingImprovement(Collection<Student> students) {
        return students.stream()
                .filter(s -> policy.evaluate(s) == ReadinessStatus.NEEDS_IMPROVEMENT)
                .sorted(Comparator.comparingDouble(Student::getOverallScore))
                .toList();
    }

    public List<Student> studentsWithMostSkills(Collection<Student> students) {
        return students.stream()
                .sorted(Comparator.comparingInt((Student s) -> s.getTechnicalSkills().size()).reversed())
                .toList();
    }
}
