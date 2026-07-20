package com.demo.lab.service;

import com.demo.lab.dao.FeedbackResponse;
import com.demo.lab.dto.FeedbackRequest;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface FeedbackService {

    List<FeedbackResponse> getAllFeedback();
    FeedbackResponse submitFeedback(FeedbackRequest feedbackRequest ,Authentication authentication);


}
