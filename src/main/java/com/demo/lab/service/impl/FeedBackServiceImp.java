package com.demo.lab.service.impl;


import com.demo.lab.dao.FeedbackResponse;
import com.demo.lab.dto.FeedbackRequest;
import com.demo.lab.model.Feedback;
import com.demo.lab.model.User;
import com.demo.lab.repository.FeedbackRepository;
import com.demo.lab.repository.UserRepository;
import com.demo.lab.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.HtmlUtils;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedBackServiceImp implements FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final UserRepository userRepository;

    @Override
    public List<FeedbackResponse> getAllFeedback() {
       return feedbackRepository.findAll().stream().map(feedback -> new FeedbackResponse(feedback.getUser().getUsername(), feedback.getMessage(), feedback.getCreatedAt())).toList();
    }

    @Override
    public FeedbackResponse submitFeedback(FeedbackRequest feedbackRequest, Authentication authentication) {

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));



        Feedback feedback = new Feedback();

        /**
         * VULNERABLE: Stored XSS
         * User-supplied feedback message is stored and later rendered
         * (e.g. on an admin dashboard) with no sanitization/encoding.
         * Payload like <script>alert(document.cookie)</script> gets
         * persisted and executes when an admin views the feedback list.
         *

         */

         /*Encode angle brackets etc. so they're stored as harmless text,
         not executable markup To fix like below
         String sanitizedMessage = HtmlUtils.htmlEscape(feedbackRequest.message());
         feedback.setMessage(sanitizedMessage); */

        // no validation lead to xss store injection
        feedback.setMessage(feedbackRequest.message());



        feedback.setUser(user);

        Feedback saved = feedbackRepository.save(feedback);

        return new FeedbackResponse(
                saved.getUser().getUsername(),
                saved.getMessage(),
                saved.getCreatedAt()
        );
    }



}
