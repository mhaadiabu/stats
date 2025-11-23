package com.attendance.ui;

import com.attendance.dao.UserDAO;
import com.attendance.models.Lecturer;
import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

  private JTextField idField;
  private JPasswordField passwordField;
  private JButton loginButton;
  private UserDAO userDAO;

  public LoginFrame() {
    this.userDAO = new UserDAO();
    initComponents();
  }

  private void initComponents() {
    setTitle("Student Attendance System - Login");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(400, 300);
    setLocationRelativeTo(null);
    setResizable(true);

    JPanel mainPanel = new JPanel();
    mainPanel.setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(15, 15, 15, 15);

    // Title
    JLabel titleLabel = new JLabel("Student Attendance System");
    titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    mainPanel.add(titleLabel, gbc);

    // ID
    JLabel idLabel = new JLabel("ID:");
    idLabel.setFont(new Font("Arial", Font.BOLD, 16));
    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.gridwidth = 1;
    gbc.anchor = GridBagConstraints.WEST;
    mainPanel.add(idLabel, gbc);

    idField = new JTextField(20);
    idField.setFont(new Font("Arial", Font.PLAIN, 16));
    gbc.gridx = 1;
    gbc.gridy = 1;
    mainPanel.add(idField, gbc);

    // Password
    JLabel passwordLabel = new JLabel("Password:");
    passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
    gbc.gridx = 0;
    gbc.gridy = 2;
    mainPanel.add(passwordLabel, gbc);

    passwordField = new JPasswordField(20);
    passwordField.setFont(new Font("Arial", Font.PLAIN, 16));
    gbc.gridx = 1;
    gbc.gridy = 2;
    mainPanel.add(passwordField, gbc);

    // Login Button
    loginButton = new JButton("Login");
    loginButton.setFont(new Font("Arial", Font.BOLD, 18));
    loginButton.setFocusPainted(false);
    loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 2;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.insets = new Insets(20, 15, 15, 15);
    mainPanel.add(loginButton, gbc);

    loginButton.addActionListener(e -> handleLogin());
    passwordField.addActionListener(e -> handleLogin());

    add(mainPanel);
  }

  private void handleLogin() {
    String id = idField.getText().trim();
    String password = new String(passwordField.getPassword());

    if (id.isEmpty() || password.isEmpty()) {
      JOptionPane.showMessageDialog(
        this,
        "Please enter both ID and password",
        "Error",
        JOptionPane.ERROR_MESSAGE
      );
      return;
    }

    Lecturer lecturer = userDAO.authenticate(id, password);

    if (lecturer != null) {
      dispose();
      new DashboardFrame(lecturer).setVisible(true);
    } else {
      JOptionPane.showMessageDialog(
        this,
        "Invalid credentials",
        "Error",
        JOptionPane.ERROR_MESSAGE
      );
      passwordField.setText("");
    }
  }
}
