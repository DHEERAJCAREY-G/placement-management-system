package com.hcl.placement.service;

import com.hcl.placement.model.SkillGapReport;
import com.hcl.placement.model.Student;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class SkillGapService {
    private final Map<String, Set<String>> roleSkills;

    public SkillGapService() {
        Map<String, Set<String>> roles = new LinkedHashMap<>();
        roles.put("Java Developer", Set.of("Java", "SQL", "Spring Boot", "Git", "REST API"));
        roles.put("Python Developer", Set.of("Python", "SQL", "Git", "FastAPI", "REST API"));
        roles.put("Full Stack Developer", Set.of("JavaScript", "React", "Node.js", "SQL", "Git"));
        roleSkills = Collections.unmodifiableMap(roles);
    }

    public Set<String> getRoles() {
        return roleSkills.keySet();
    }

    public SkillGapReport analyze(Student student, String role) {
        Set<String> required = roleSkills.get(role);
        if (required == null) throw new IllegalArgumentException("Unknown role: " + role);

        Set<String> normalizedStudentSkills = student.getTechnicalSkills().stream()
                .map(String::toLowerCase)
                .collect(java.util.stream.Collectors.toSet());

        Set<String> present = new LinkedHashSet<>();
        Set<String> missing = new LinkedHashSet<>();
        for (String skill : required) {
            if (normalizedStudentSkills.contains(skill.toLowerCase())) present.add(skill);
            else missing.add(skill);
        }
        return new SkillGapReport(student.getName(), role,
                Collections.unmodifiableSet(present), Collections.unmodifiableSet(missing));
    }
}
