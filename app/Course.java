package com.example.lab4_faatihah;


public class Course {


    String courseId;
    String courseName;

    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    /*public List(String listId, String listName) {
        this.listId = listId;
        this.listName = listName;
    }*/


    public Course(){}

}
