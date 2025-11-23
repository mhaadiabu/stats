package com.attendance.ui;

import com.attendance.dao.AttendanceDAO;
import com.attendance.dao.StudentDAO;
import com.attendance.models.Course;
import com.attendance.models.Lecturer;
import com.attendance.models.Student;
import java.awt.*;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AttendancePanel extends JFrame {

  private Course course;
  private Lecturer lecturer;
  private StudentDAO studentDAO;
  private AttendanceDAO attendanceDAO;
  private JTable attendanceTable;
  private DefaultTableModel tableModel;

  public AttendancePanel(Course course, Lecturer lecturer) {
    this.course = course;
    this.lecturer = lecturer;
    this.studentDAO = new StudentDAO();
    this.attendanceDAO = new AttendanceDAO();
    initComponents();
    loadStudents();
    loadAttendance();
  }

  private void initComponents() {
    setTitle(
      "Mark Attendance - " +
        course.getCourseCode() +
        " - " +
        course.getCourseName()
    );
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setSize(800, 500);
    setLocationRelativeTo(null);
    setResizable(true);

    JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

    // Header
    JLabel headerLabel = new JLabel(
      "Attendance for: " + course.getCourseCode()
    );
    headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
    mainPanel.add(headerLabel, BorderLayout.NORTH);

    // Table
    String[] columnNames = { "Student ID", "Student Name", "Status" };
    tableModel = new DefaultTableModel(columnNames, 0) {
      @Override
      public boolean isCellEditable(int row, int column) {
        return column == 2;
      }
    };

    attendanceTable = new JTable(tableModel);
    attendanceTable.setFont(new Font("Arial", Font.PLAIN, 16));
    attendanceTable.setRowHeight(35);
    attendanceTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));

    JComboBox<String> statusComboBox = new JComboBox<>(
      new String[] { "Present", "Absent", "Absent Without Excuse", "Late" }
    );
    attendanceTable
      .getColumnModel()
      .getColumn(2)
      .setCellEditor(new DefaultCellEditor(statusComboBox));

    JScrollPane scrollPane = new JScrollPane(attendanceTable);
    mainPanel.add(scrollPane, BorderLayout.CENTER);

    // Buttons
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));

    JButton saveButton = new JButton("Save Attendance");
    saveButton.setFont(new Font("Arial", Font.BOLD, 16));
    saveButton.setFocusPainted(false);
    saveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    saveButton.addActionListener(e -> saveAttendance());
    buttonPanel.add(saveButton);

    JButton cancelButton = new JButton("Cancel");
    cancelButton.setFont(new Font("Arial", Font.BOLD, 16));
    cancelButton.setFocusPainted(false);
    cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    cancelButton.addActionListener(e -> dispose());
    buttonPanel.add(cancelButton);

    mainPanel.add(buttonPanel, BorderLayout.SOUTH);

    add(mainPanel);
  }

  private void loadStudents() {
    List<Student> students = studentDAO.getStudentsByCourse(
      course.getCourseCode()
    );
    tableModel.setRowCount(0);

    for (Student student : students) {
      Object[] row = {
        student.getStudentId(),
        student.getFullName(),
        "Present",
      };
      tableModel.addRow(row);
    }
  }

  private void loadAttendance() {
    int sessionId = attendanceDAO.getOrCreateSession(course.getCourseCode());
    if (sessionId != -1) {
      Map<String, String> records = attendanceDAO.getAttendanceRecords(
        sessionId
      );
      for (int i = 0; i < tableModel.getRowCount(); i++) {
        String studentId = (String) tableModel.getValueAt(i, 0);
        if (records.containsKey(studentId)) {
          String status = records.get(studentId);
          // Map DB status to display
          if ("AbsentWithoutExcuse".equals(status)) {
            status = "Absent Without Excuse";
          }
          tableModel.setValueAt(status, i, 2);
        }
      }
    }
  }

  private void saveAttendance() {
    int sessionId = attendanceDAO.getOrCreateSession(course.getCourseCode());

    if (sessionId == -1) {
      JOptionPane.showMessageDialog(
        this,
        "Error getting attendance session",
        "Error",
        JOptionPane.ERROR_MESSAGE
      );
      return;
    }

    boolean allSaved = true;
    for (int i = 0; i < tableModel.getRowCount(); i++) {
      String studentId = (String) tableModel.getValueAt(i, 0);
      String status = (String) tableModel.getValueAt(i, 2);

      // Map display status to database value
      if ("Absent Without Excuse".equals(status)) {
        status = "AbsentWithoutExcuse";
      }

      boolean saved = attendanceDAO.saveAttendanceRecord(
        sessionId,
        studentId,
        status
      );
      if (!saved) {
        allSaved = false;
      }
    }

    if (allSaved) {
      JOptionPane.showMessageDialog(
        this,
        "Attendance saved successfully!",
        "Success",
        JOptionPane.INFORMATION_MESSAGE
      );
      dispose();
    } else {
      JOptionPane.showMessageDialog(
        this,
        "Some records failed to save",
        "Warning",
        JOptionPane.WARNING_MESSAGE
      );
    }
  }
}
