package com.example.demo.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.example.demo.model.enums.NotificationChannel;
import com.example.demo.model.enums.NotificationStatus;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationDto {
    @NotBlank(message = "Заголовок не должен быть пустым")
    private String title;
    @NotBlank(message = "Текст сообщения не должен быть пустым")
    private String message;
    @NotNull(message = "Канал обязателен")
    private NotificationChannel channel;
    private NotificationStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
    @NotNull(message = "Идентификатор получателя обязателен")
    private Long recipientId;
}