package com.demo.lab.dao;

import java.time.LocalDateTime;

public record FeedbackResponse(
        String username,
        String message,
        LocalDateTime createdAt
) {
}
