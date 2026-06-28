package com.taskmanager;

import com.taskmanager.ui.MainWindow;
import javax.swing.*;

/**
 * TaskManagerApp - Main application entry point.
 * Launches the Task Manager application with SwingUtilities for thread safety.
 */
public class TaskManagerApp {
    
    /**
     * Main method - Application entry point.
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Set system look and feel for better integration
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Launch application on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                MainWindow mainWindow = new MainWindow();
                mainWindow.show();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Error starting application: " + e.getMessage(),
                    "Application Error",
                    JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }
}