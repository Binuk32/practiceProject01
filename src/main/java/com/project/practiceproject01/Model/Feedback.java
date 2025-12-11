package com.project.practiceproject01.Model;

import jakarta.persistence.*;

@Entity
@Table(name="feedback")
public class Feedback {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    @Column(name="name")
    private String name;
    @Column(name="email")
    private String email;
    @Column(name="course_title")
    private String course_title;
    @Column(name="feedback")
    private String feedback;
    @Column(name="rating")
    private Integer rating;


    public Feedback() {
        this.id=null;
        this.name="";
        this.email="";
        this.course_title="";
        this.feedback="";
        this.rating=0;
    }

    public Feedback(Integer id, String name, String email, String course_title, String feedback, Integer rating) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course_title = course_title;
        this.feedback = feedback;
        this.rating = rating;
    }

    public void setName(String name) {
            this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setCourse_title(String course_title) {
        this.course_title = course_title;
    }

    public String getCourse_title() {
        return course_title;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public Integer getRating() {
        return rating;
    }
}
