package com.example.springdemo;

public class Student {
    private Course course;

    // Constructor Injection
    public Student(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student is enrolled in course: " + course.getCourseName());
    }
}
