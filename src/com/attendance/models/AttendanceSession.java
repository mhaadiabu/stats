package com.attendance.models;

import java.sql.Date;
import java.sql.Timestamp;

public class AttendanceSession {
    private int sessionId;
    private String courseCode;
    private Date sessionDate;
    private Timestamp createdAt;

    public AttendanceSession() {
    }

    public AttendanceSession(int sessionId, String courseCode, Date sessionDate) {
        this.sessionId = sessionId;
        this.courseCode = courseCode;
        this.sessionDate = sessionDate;
    }

    public int getSessionId() {
        return sessionId;
    }

    public void setSessionId(int sessionId) {
        this.sessionId = sessionId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public Date getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(Date sessionDate) {
        this.sessionDate = sessionDate;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
