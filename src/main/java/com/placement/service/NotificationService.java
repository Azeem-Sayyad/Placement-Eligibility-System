package com.placement.service;

import com.placement.model.*;
import com.placement.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);
    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public void notifyStudent(Student s, List<String> reasons) {
        String message = "Dear " + s.getName() + ", you are not eligible for placement: "
                + String.join(", ", reasons) + ".";
        repo.save(new Notification(s.getRollNo(), message));
        log.info("NOTIFICATION [{}] {}", s.getRollNo(), message);
    }
}
