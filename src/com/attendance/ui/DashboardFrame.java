package com.attendance.ui;

import com.attendance.dao.CourseDAO;
import com.attendance.models.Course;
import com.attendance.models.Lecturer;
import java.awt.*;
import java.util.List;
import javax.swing.*;

public class DashboardFrame extends JFrame {

  private Lecturer lecturer;
  private CourseDAO courseDAO;
  private JList<Course> courseList;
  private DefaultListModel<Course> courseListModel;

  public DashboardFrame(Lecturer lecturer) {
    this.lecturer = lecturer;
    this.courseDAO = new CourseDAO();
    initComponents();
    loadCourses();
  }

  private void initComponents() {
    setTitle("Dashboard - " + lecturer.getFullName());
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(600, 400);
    setLocationRelativeTo(null);
    setResizable(true);

    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    // Header
    JPanel headerPanel = new JPanel(new BorderLayout());
    JLabel welcomeLabel = new JLabel("Welcome, " + lecturer.getFullName());
    welcomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
    headerPanel.add(welcomeLabel, BorderLayout.WEST);

    JButton logoutButton = new JButton("Logout");
    logoutButton.setFocusPainted(false);
    logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    logoutButton.addActionListener(e -> {
      dispose();
      new LoginFrame().setVisible(true);
    });
    headerPanel.add(logoutButton, BorderLayout.EAST);
    mainPanel.add(headerPanel, BorderLayout.NORTH);

    // Course List
    JPanel centerPanel = new JPanel(new BorderLayout(5, 5));

    JLabel courseLabel = new JLabel("Select a Course:");
    courseLabel.setFont(new Font("Arial", Font.BOLD, 18));
    courseLabel.setForeground(Color.decode("#333333"));
    centerPanel.add(courseLabel, BorderLayout.NORTH);

    courseListModel = new DefaultListModel<>();
    courseList = new JList<>(courseListModel);
    courseList.setFont(new Font("Arial", Font.PLAIN, 16));
    courseList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    JScrollPane scrollPane = new JScrollPane(courseList);
    centerPanel.add(scrollPane, BorderLayout.CENTER);

    mainPanel.add(centerPanel, BorderLayout.CENTER);

    // Buttons
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

    JButton markAttendanceButton = new JButton("Mark Attendance");
    markAttendanceButton.setFont(new Font("Arial", Font.BOLD, 16));
    markAttendanceButton.setFocusPainted(false);
    markAttendanceButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    markAttendanceButton.addActionListener(e -> openAttendancePanel());
    buttonPanel.add(markAttendanceButton);

    mainPanel.add(buttonPanel, BorderLayout.SOUTH);

    add(mainPanel);
  }

  private void loadCourses() {
    List<Course> courses = courseDAO.getCoursesByLecturer(lecturer.getId());
    courseListModel.clear();
    for (Course course : courses) {
      courseListModel.addElement(course);
    }
  }

  private void openAttendancePanel() {
    Course selectedCourse = courseList.getSelectedValue();
    if (selectedCourse == null) {
      JOptionPane.showMessageDialog(
        this,
        "Please select a course first",
        "Error",
        JOptionPane.ERROR_MESSAGE
      );
      return;
    }

    new AttendancePanel(selectedCourse, lecturer).setVisible(true);
  }
}
