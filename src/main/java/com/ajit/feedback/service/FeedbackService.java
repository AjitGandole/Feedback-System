package com.ajit.feedback.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ajit.feedback.entity.Feedback;
import com.ajit.feedback.repository.FeedbackRepository;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    // Save feedback
    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    // Get all feedback
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    // Get feedback by ID
    public Feedback getFeedbackById(Integer id) {
        return feedbackRepository.findById(id).orElse(null);
    }

    // Delete feedback
    public void deleteFeedback(Integer id) {
        feedbackRepository.deleteById(id);
    }
    
    public Feedback updateFeedback(Integer id, Feedback updatedFeedback) {

        Feedback existing = feedbackRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setEmployeeName(updatedFeedback.getEmployeeName());
            existing.setEmployeeId(updatedFeedback.getEmployeeId());
            existing.setMeetingTitle(updatedFeedback.getMeetingTitle());
            existing.setMeetingDate(updatedFeedback.getMeetingDate());
            existing.setRating(updatedFeedback.getRating());
            existing.setComments(updatedFeedback.getComments());

            return feedbackRepository.save(existing);
        }

        return null;
    }
}