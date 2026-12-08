package com.placement.service;

import com.placement.exception.*;
import com.placement.model.*;
import com.placement.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class EligibilityService {
    private final StudentRepository students;
    private final CompanyRepository companies;

    public EligibilityService(StudentRepository students, CompanyRepository companies) {
        this.students = students;
        this.companies = companies;
    }

    // Empty list means eligible
    public List<String> reasons(Student s, Company c) {
        List<String> r = new ArrayList<>();
        if (s.getCgpa() < c.getMinCgpa()) r.add("CGPA below " + c.getMinCgpa());
        if (s.getAttendance() < c.getMinAttendance()) r.add("attendance below " + c.getMinAttendance() + "%");
        if (s.getBacklogs() > c.getMaxBacklogs()) r.add("backlogs above " + c.getMaxBacklogs());
        if (s.getSkillScore() < c.getMinSkillScore()) r.add("skill score below " + c.getMinSkillScore());
        return r;
    }

    // Throwing here triggers EligibilityAspect
    public void evaluate(Long studentId, Long companyId) {
        Student s = students.findById(studentId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Student not found"));
        Company c = companies.findById(companyId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Company not found"));
        List<String> r = reasons(s, c);
        if (!r.isEmpty()) {
            r.add(0, "criteria of " + c.getName() + " not met");
            throw new NotEligibleException(s, r);
        }
    }
}
