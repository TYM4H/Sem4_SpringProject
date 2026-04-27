package com.example.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.demo.model.dto.NotificationDto;
import com.example.demo.model.entity.Notification;
import com.example.demo.model.enums.NotificationChannel;
import com.example.demo.model.enums.NotificationStatus;
import com.example.demo.service.NotificationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;
    private NotificationDto mapToDto(Notification response) {
        return NotificationDto.builder()
                .title(response.getTitle())
                .message(response.getMessage())
                .channel(response.getChannel())
                .status(response.getStatus())
                .createdAt(response.getCreatedAt())
                .sentAt(response.getSentAt())
                .recipientId(response.getRecipient().getId())
                .build();
    }
    @PostMapping("/add")
    public NotificationDto createNotification(@RequestBody @Valid
                                              NotificationDto request) {
        Notification response =
                notificationService.createNotification(request);
        return mapToDto(response);
    }
    @GetMapping("/all")
    public List<NotificationDto> getAllNotifications() {
        return notificationService.getAllNotifications().stream()
                .map(this::mapToDto)
                .toList();
    }
    @GetMapping("/{id}")
    public NotificationDto getNotificationById(@PathVariable Long id) {
        Notification response = notificationService.getNotificationById(id);
        return mapToDto(response);
    }
    @PutMapping("/{id}")
    public NotificationDto updateNotification(@PathVariable Long id,
                                              @RequestBody @Valid
                                              NotificationDto request) {
        Notification response = notificationService.updateNotification(id,
                request);
        return mapToDto(response);
    }
    @DeleteMapping("/{id}")
    public String deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return "Уведомление удалено";
    }
    @GetMapping("/status/{status}")
    public List<NotificationDto> getByStatus(@PathVariable
                                             NotificationStatus status) {
        return notificationService.getNotificationsByStatus(status).stream()
                .map(this::mapToDto)
                .toList();
    }
    @GetMapping("/channel/{channel}")
    public List<NotificationDto> getByChannel(@PathVariable
                                              NotificationChannel channel) {
        return
                notificationService.getNotificationsByChannel(channel).stream()
                        .map(this::mapToDto)
                        .toList();
    }
    @GetMapping("/recipient/{recipientId}")
    public List<NotificationDto> getByRecipientId(@PathVariable Long
                                                          recipientId) {
        return
                notificationService.getNotificationsByRecipientId(recipientId).stream()
                        .map(this::mapToDto)
                        .toList();
    }
    @GetMapping("/search")
    public List<NotificationDto> searchByStatusAndChannel(
            @RequestParam NotificationStatus status,
            @RequestParam NotificationChannel channel) {
        return notificationService.getNotificationByStatusAndChannel(status, channel).stream()
                .map(this::mapToDto)
                .toList();
    }
    @GetMapping("/all/sorted")
    public List<NotificationDto> findByOrderByCreatedAt() {
        return notificationService.getNotificationByOrderByCreatedAtDesc().stream()
                .map(this::mapToDto)
                .toList();
    }

    @GetMapping("/recipient/{recipientId}/status/{status}")
    public List<NotificationDto> findByRecipientIdAndStatus(
            @PathVariable Long recipientId,
            @PathVariable NotificationStatus status
    ) {
        return notificationService.getNotificationsByRecipientIdAndStatus(status, recipientId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }
}