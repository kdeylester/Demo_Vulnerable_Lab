package com.demo.lab.controller;


import com.demo.lab.dao.FeedbackResponse;
import com.demo.lab.dto.FeedbackRequest;
import com.demo.lab.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class FeedBackController {

    private final FeedbackService feedbackService;

    @PostMapping("/feedback")
    public ResponseEntity<FeedbackResponse> submitFeedback(
            @RequestBody FeedbackRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(feedbackService.submitFeedback(request, authentication));
    }

    @GetMapping("/admin")
    public ResponseEntity<List<FeedbackResponse>> getAllFeedback() {
        return ResponseEntity.ok(feedbackService.getAllFeedback());
    }
}
