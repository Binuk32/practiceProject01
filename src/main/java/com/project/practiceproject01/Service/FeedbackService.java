package com.project.practiceproject01.Service;

import com.project.practiceproject01.Model.Feedback;
import com.project.practiceproject01.Repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {
    @Autowired
    FeedbackRepository feedbackRepository;

    public Feedback save (Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public void delete (int id) {
        feedbackRepository.deleteById(id);
    }

}
