package com.demo.lab.repository;

import com.demo.lab.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository  extends JpaRepository<Feedback, Long> {

}
