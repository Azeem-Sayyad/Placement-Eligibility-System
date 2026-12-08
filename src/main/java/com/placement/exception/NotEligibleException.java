package com.placement.exception;

import com.placement.model.Student;
import java.util.List;

public class NotEligibleException extends RuntimeException {
    private final transient Student student;
    private final transient List<String> reasons;

    public NotEligibleException(Student student, List<String> reasons) {
        super(student.getName() + " is not eligible: " + String.join(", ", reasons));
        this.student = student;
        this.reasons = reasons;
    }
    public Student getStudent() { return student; }
    public List<String> getReasons() { return reasons; }
}
