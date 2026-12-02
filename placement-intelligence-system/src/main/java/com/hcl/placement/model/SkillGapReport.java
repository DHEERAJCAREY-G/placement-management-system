package com.hcl.placement.model;

import java.util.Set;

public record SkillGapReport(String studentName, String targetRole, Set<String> presentSkills, Set<String> missingSkills) {}
