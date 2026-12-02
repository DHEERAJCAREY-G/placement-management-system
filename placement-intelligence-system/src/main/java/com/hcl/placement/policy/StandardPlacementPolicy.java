package com.hcl.placement.policy;

import com.hcl.placement.model.ReadinessStatus;
import com.hcl.placement.model.Student;

/**
 * Placement policy is isolated here so future policy changes do not require
 * redesigning StudentService or the analytics layer.
 */
public class StandardPlacementPolicy implements PlacementPolicy {
    private static final double NORMAL_MIN_CGPA = 7.5;
    private static final double EXCEPTION_MIN_CGPA = 7.0;
    private static final double EXCEPTION_MIN_CODING = 80.0;
    private static final int EXCEPTION_MIN_SKILLS = 3;
    private static final double READY_MIN_OVERALL = 75.0;
    private static final double READY_MIN_ATTENDANCE = 75.0;

    @Override
    public boolean isEligible(Student student) {
        if (student.getCgpa() >= NORMAL_MIN_CGPA) {
            return true;
        }
        return student.getCgpa() >= EXCEPTION_MIN_CGPA
                && student.getCgpa() < NORMAL_MIN_CGPA
                && student.getCodingScore() >= EXCEPTION_MIN_CODING
                && student.getTechnicalSkills().size() >= EXCEPTION_MIN_SKILLS;
    }

    @Override
    public ReadinessStatus evaluate(Student student) {
        if (!isEligible(student)) {
            return ReadinessStatus.NOT_ELIGIBLE;
        }
        if (student.getOverallScore() >= READY_MIN_OVERALL
                && student.getAttendance() >= READY_MIN_ATTENDANCE) {
            return ReadinessStatus.PLACEMENT_READY;
        }
        return ReadinessStatus.NEEDS_IMPROVEMENT;
    }
}
