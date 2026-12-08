package com.placement.controller;

import com.placement.exception.ApiException;
import com.placement.model.*;
import com.placement.repository.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PlacementController {
    private final StudentRepository students;
    private final NotificationRepository notifications;

    public PlacementController(StudentRepository students, NotificationRepository notifications) {
        this.students = students;
        this.notifications = notifications;
    }

    @GetMapping("/students")
    public List<Student> all() { return students.findAll(); }

    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public Student add(@Valid @RequestBody Student s) {
        if (students.existsByRollNo(s.getRollNo()))
            throw new ApiException(HttpStatus.CONFLICT, "Roll number already exists");
        s.setStatus("PENDING");
        return students.save(s);
    }

    @DeleteMapping("/students/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        if (!students.existsById(id)) throw new ApiException(HttpStatus.NOT_FOUND, "Student not found");
        students.deleteById(id);
    }

    @GetMapping("/notifications")
    public List<Notification> notifications() { return notifications.findAll(); }
}
