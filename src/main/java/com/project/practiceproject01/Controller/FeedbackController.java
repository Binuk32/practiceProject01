package com.project.practiceproject01.Controller;

import com.project.practiceproject01.Model.Feedback;
import com.project.practiceproject01.Service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {
    @Autowired
    FeedbackService feedbackService;

    @PostMapping("/add")
    public Feedback save(@RequestBody Feedback feedback) {
        return feedbackService.save(feedback);
    }

    @DeleteMapping("/delete{id}")
    public String delete(@PathVariable int id) {
        feedbackService.delete(id);
        return "Feedback deleted";
    }


}
