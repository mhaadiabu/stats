package com.attendance.models;

public class Course {
    private String courseCode;
    private String courseName;
    private int lecturerId;

    public Course() {
    }

    public Course(String courseCode, String courseName, int lecturerId) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.lecturerId = lecturerId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getLecturerId() {
        return lecturerId;
    }

    public void setLecturerId(int lecturerId) {
        this.lecturerId = lecturerId;
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseName;
    }
}
