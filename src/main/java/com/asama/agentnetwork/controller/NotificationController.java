package com.asama.agentnetwork.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.asama.agentnetwork.entity.Notification;
import com.asama.agentnetwork.service.NotificationService;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {
	private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping("/agents/{agentId}")
    public List<Notification> getNotifications(
            @PathVariable Long agentId) {

        return notificationService.getNotifications(agentId);
    }

}
