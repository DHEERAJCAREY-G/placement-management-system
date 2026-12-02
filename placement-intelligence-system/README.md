# HCL Advanced Java Mini Hackathon – Placement Intelligence System

## 1. Application Overview
A Java 17 console application for managing student placement data, evaluating placement readiness, ranking students, generating analytics, validating input, and performing skill-gap analysis.

## 2. Main Features
- Add, remove, search and display students
- Placement readiness classification
- Student ranking using weighted overall score
- Top 5 students
- Best-performing department
- Average coding score by department
- Most common technical skills
- Students with the highest number of skills
- Students requiring improvement
- Validation and custom exception handling
- New 7.0–7.5 CGPA policy exception
- Creative feature: skill-gap analysis for target roles

## 3. Placement Criteria
### Overall score
- Coding: 40%
- Aptitude: 25%
- Interview: 25%
- Attendance: 10%

### Readiness
**PLACEMENT READY** when the student is eligible, has overall score >= 75 and attendance >= 75.

**NEEDS IMPROVEMENT** when the student is eligible but does not meet the readiness thresholds.

**NOT ELIGIBLE** when the student does not satisfy the placement eligibility policy.

### New policy
- CGPA >= 7.5: normally eligible.
- CGPA 7.0 to below 7.5: eligible only when Coding Score >= 80 AND technical skills >= 3.
- CGPA below 7.0: not eligible.

The policy is isolated behind the `PlacementPolicy` interface so it can be changed without redesigning the rest of the application.

## 4. Java Concepts Used
- OOP and encapsulation: `Student`, services
- Interface and polymorphism: `PlacementPolicy` / `StandardPlacementPolicy`
- Collections and generics: `Map`, `Set`, `List`, `Collection`
- Custom exceptions: validation and duplicate/missing student handling
- Lambda expressions and method references
- Stream API: ranking, grouping, flattening skills, filtering
- Optional: student lookup
- `java.time.LocalDate`: report date
- Records: `DepartmentStats`, `SkillGapReport`
- Immutable collections: `Set.of`, `List.copyOf`, unmodifiable collections

## 5. AI-Assisted Development Review
### Original AI-generated code
```java
public List<Student> getTopStudents(List<Student> students) {
    return students.stream()
            .sorted((a, b) -> Double.compare(b.getOverallScore(), a.getOverallScore()))
            .limit(5)
            .collect(Collectors.toList());
}
```

### Modified code
```java
public List<Student> topStudents(Collection<Student> students, int limit) {
    return students.stream()
            .sorted(Comparator.comparingDouble(Student::getOverallScore).reversed())
            .limit(limit)
            .toList();
}
```

### Review
The original version worked, but it used a manually written comparator and unnecessarily restricted the input to `List`. The improved version uses `Comparator.comparingDouble` for readability, accepts any `Collection`, and uses `Stream.toList()` in Java 17. The method also accepts a configurable limit rather than hard-coding 5.

## 6. Creative Feature – Skill Gap Analysis
The application compares a student's skills with the skills required for:
- Java Developer
- Python Developer
- Full Stack Developer

It reports matching skills, missing skills and a simple learning recommendation.

## 7. Project Structure
```
src/main/java/com/hcl/placement/
├── Main.java
├── exception/
├── model/
├── policy/
├── service/
└── util/
```

## 8. Run
Requirements: Java 17+ and Maven.

```bash
mvn clean compile
mvn exec:java
```

The application starts with sample data so the analytics can be demonstrated immediately.

## 9. Demo Scenario
1. Display all students.
2. Show Top 5 ranking.
3. Show analytics.
4. Check S103: CGPA 7.2, coding 85, 4 skills – demonstrates the new exception policy.
5. Check S108: CGPA 7.4, coding 78, 2 skills – demonstrates rejection under the exception policy.
6. Add a student with invalid CGPA such as 11 – demonstrates validation.
7. Run Skill Gap Analysis for a Java Developer.
8.there is eligibilty criteria for company specific placement listing

