package com.attendance.models;

public class Lecturer {

  private int id;
  private String lecturerId;
  private String password;
  private String fullName;

  public Lecturer() {}

  public Lecturer(int id, String lecturerId, String fullName) {
    this.id = id;
    this.lecturerId = lecturerId;
    this.fullName = fullName;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getLecturerId() {
    return lecturerId;
  }

  public void setLecturerId(String lecturerId) {
    this.lecturerId = lecturerId;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  @Override
  public String toString() {
    return fullName + " (" + lecturerId + ")";
  }
}
