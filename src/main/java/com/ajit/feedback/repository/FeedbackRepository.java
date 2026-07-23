package com.ajit.feedback.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ajit.feedback.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {

}