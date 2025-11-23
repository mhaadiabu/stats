package com.attendance;

import com.attendance.ui.LoginFrame;
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import javax.swing.*;

public class Main {

  public static void main(String[] args) {
    // Set look and feel
    try {
      UIManager.setLookAndFeel(new FlatLightLaf());
      UIManager.put("Component.accentColor", Color.decode("#FF46A2"));
    } catch (Exception e) {
      e.printStackTrace();
    }

    // Launch application
    SwingUtilities.invokeLater(() -> {
      LoginFrame loginFrame = new LoginFrame();
      loginFrame.setVisible(true);
    });
  }
}
