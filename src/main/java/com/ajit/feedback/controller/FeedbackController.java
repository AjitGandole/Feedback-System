package com.ajit.feedback.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ajit.feedback.entity.Feedback;
import com.ajit.feedback.service.FeedbackService;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    // Save Feedback
    @PostMapping
    public Feedback saveFeedback(@RequestBody Feedback feedback) {
        return feedbackService.saveFeedback(feedback);
    }

    // Get All Feedback
    @GetMapping
    public List<Feedback> getAllFeedback() {
        return feedbackService.getAllFeedback();
    }

    // Get Feedback By ID
    @GetMapping("/{id}")
    public Feedback getFeedbackById(@PathVariable Integer id) {
        return feedbackService.getFeedbackById(id);
    }

    // Delete Feedback
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable Integer id) {
        feedbackService.deleteFeedback(id);
        return "Feedback deleted successfully!";
    }
    @PutMapping("/{id}")
    public Feedback updateFeedback(@PathVariable Integer id,
                                   @RequestBody Feedback feedback) {
        return feedbackService.updateFeedback(id, feedback);
    }
}