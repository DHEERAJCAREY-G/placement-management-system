package com.hcl.placement.policy;

import com.hcl.placement.model.ReadinessStatus;
import com.hcl.placement.model.Student;

public interface PlacementPolicy {
    ReadinessStatus evaluate(Student student);
    boolean isEligible(Student student);
}
