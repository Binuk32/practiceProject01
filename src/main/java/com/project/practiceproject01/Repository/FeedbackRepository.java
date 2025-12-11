package com.project.practiceproject01.Repository;

import com.project.practiceproject01.Model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {

}
