package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Course {

    private int id = 401;
    private String course = "Full Stack Development";
    private String dateOfCompletion = "30-Apr-2026";

    @Override
    public String toString() {
        return course + " (Completion: " + dateOfCompletion + ")";
    }
}