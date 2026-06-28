package com.taskmanager.ui;

import com.taskmanager.model.TaskManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * SettingsWindow - Application settings and data management window.
 * Provides options for data management and application configuration.
 */
public class SettingsWindow extends JDialog {
    private TaskManager taskManager;
    
    public SettingsWindow(JFrame parent) {
        super(parent, "// SETTINGS", true);
        taskManager = TaskManager.getInstance();
        initializeUI();
    }
    
    /**
     * Initialize the Settings window UI.
     */
    private void initializeUI() {
        setSize(500, 420);
        setLocationRelativeTo(getParent());
        setResizable(false);
        getContentPane().setBackground(ThemeManager.BG_DARK);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(ThemeManager.BG_DARK);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setOpaque(false);
        JLabel headerLabel = ThemeManager.createLabel("// SETTINGS", ThemeManager.SUBTITLE_FONT);
        headerLabel.setForeground(ThemeManager.NEON_ORANGE);
        headerPanel.add(headerLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        
        // Data Management Card
        JPanel dataCard = ThemeManager.createCardPanel();
        dataCard.setLayout(new BoxLayout(dataCard, BoxLayout.Y_AXIS));
        dataCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        
        JLabel dataTitle = ThemeManager.createLabel("Data Management", ThemeManager.SUBTITLE_FONT);
        dataTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        dataCard.add(dataTitle);
        dataCard.add(Box.createVerticalStrut(15));
        
        // Export button
        JButton exportButton = ThemeManager.createPrimaryButton("Export Tasks");
        exportButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        exportButton.addActionListener(e -> exportTasks());
        dataCard.add(exportButton);
        dataCard.add(Box.createVerticalStrut(10));
        
        // Clear all button
        JButton clearButton = ThemeManager.createDangerButton("Clear All Tasks");
        clearButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        clearButton.addActionListener(e -> clearAllTasks());
        dataCard.add(clearButton);
        
        contentPanel.add(dataCard);
        contentPanel.add(Box.createVerticalStrut(15));
        
        // Statistics Card
        JPanel statsCard = ThemeManager.createCardPanel();
        statsCard.setLayout(new BoxLayout(statsCard, BoxLayout.Y_AXIS));
        statsCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        
        JLabel statsTitle = ThemeManager.createLabel("Statistics", ThemeManager.SUBTITLE_FONT);
        statsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(statsTitle);
        statsCard.add(Box.createVerticalStrut(15));
        
        int[] stats = taskManager.getStatistics();
        
        JLabel totalLabel = ThemeManager.createLabel("Total Tasks: " + stats[0], ThemeManager.BODY_FONT);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(totalLabel);
        statsCard.add(Box.createVerticalStrut(8));
        
        JLabel completedLabel = ThemeManager.createLabel("Completed: " + stats[1], ThemeManager.BODY_FONT);
        completedLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(completedLabel);
        statsCard.add(Box.createVerticalStrut(8));
        
        JLabel pendingLabel = ThemeManager.createLabel("Pending: " + stats[2], ThemeManager.BODY_FONT);
        pendingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(pendingLabel);
        
        contentPanel.add(statsCard);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Close button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        
        JButton closeButton = ThemeManager.createPrimaryButton("Close");
        closeButton.addActionListener(e -> dispose());
        
        buttonPanel.add(closeButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Export tasks to a text file.
     */
    private void exportTasks() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Tasks");
        fileChooser.setSelectedFile(new java.io.File("tasks_export.txt"));
        
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            java.io.File file = fileChooser.getSelectedFile();
            try (java.io.PrintWriter writer = new java.io.PrintWriter(file)) {
                writer.println("Task Manager - Export");
                writer.println("Generated: " + java.time.LocalDateTime.now());
                writer.println("=" .repeat(50));
                writer.println();
                
                for (com.taskmanager.model.Task task : taskManager.getAllTasks()) {
                    writer.println("ID: " + task.getId());
                    writer.println("Title: " + task.getTitle());
                    writer.println("Description: " + task.getDescription());
                    writer.println("Priority: " + task.getPriority());
                    writer.println("Category: " + task.getCategory());
                    writer.println("Status: " + (task.isCompleted() ? "Completed" : "Pending"));
                    writer.println("Created: " + task.getCreatedAt());
                    writer.println("Due Date: " + (task.getDueDate() != null ? task.getDueDate() : "No due date"));
                    writer.println("-".repeat(50));
                    writer.println();
                }
                
                ThemeManager.showMessage(this, 
                    "Tasks exported successfully to:\n" + file.getAbsolutePath(), 
                    "Export Successful", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                ThemeManager.showMessage(this, 
                    "Error exporting tasks: " + e.getMessage(), 
                    "Export Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Clear all tasks after confirmation.
     */
    private void clearAllTasks() {
        boolean confirmed = ThemeManager.showConfirmDialog(this,
            "Are you sure you want to delete ALL tasks?\nThis action cannot be undone.",
            "Confirm Clear All");
        
        if (confirmed) {
            taskManager.clearAllTasks();
            ThemeManager.showMessage(this, "All tasks have been deleted.", 
                                   "Tasks Cleared", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        }
    }
}