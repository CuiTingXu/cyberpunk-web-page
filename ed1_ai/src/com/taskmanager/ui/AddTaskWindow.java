package com.taskmanager.ui;

import com.taskmanager.model.TaskManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * AddTaskWindow - Window for adding new tasks.
 * Provides form inputs for all task properties.
 */
public class AddTaskWindow extends JDialog {
    private TaskManager taskManager;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<String> priorityCombo;
    private JComboBox<String> categoryCombo;
    private JTextField dueDateField;
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    public AddTaskWindow(JFrame parent) {
        super(parent, "// NEW TASK", true);
        taskManager = TaskManager.getInstance();
        initializeUI();
    }
    
    /**
     * Initialize the Add Task window UI.
     */
    private void initializeUI() {
        setSize(480, 520);
        setLocationRelativeTo(getParent());
        setResizable(false);
        getContentPane().setBackground(ThemeManager.BG_DARK);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(ThemeManager.BG_DARK);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setOpaque(false);
        JLabel headerLabel = ThemeManager.createLabel("// CREATE NEW TASK", ThemeManager.SUBTITLE_FONT);
        headerLabel.setForeground(ThemeManager.NEON_ORANGE);
        headerPanel.add(headerLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = ThemeManager.createCardPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Title field
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(ThemeManager.createLabel("Title *:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        titleField = ThemeManager.createTextField(20);
        formPanel.add(titleField, gbc);
        
        // Description field
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(ThemeManager.createLabel("Description:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
        descriptionArea = ThemeManager.createTextArea(4, 20);
        JScrollPane descScrollPane = new JScrollPane(descriptionArea);
        descScrollPane.setPreferredSize(new Dimension(250, 80));
        formPanel.add(descScrollPane, gbc);
        
        // Priority combo
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(ThemeManager.createLabel("Priority:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1;
        priorityCombo = ThemeManager.createComboBox(new String[]{"LOW", "MEDIUM", "HIGH"});
        formPanel.add(priorityCombo, gbc);
        
        // Category combo
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(ThemeManager.createLabel("Category:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1;
        categoryCombo = ThemeManager.createComboBox(new String[]{"PERSONAL", "WORK", "STUDY"});
        formPanel.add(categoryCombo, gbc);
        
        // Due date field
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(ThemeManager.createLabel("Due Date:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1;
        dueDateField = ThemeManager.createTextField(20);
        dueDateField.setToolTipText("Format: yyyy-MM-dd HH:mm (e.g., 2024-12-31 18:00)");
        formPanel.add(dueDateField, gbc);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);
        
        JButton cancelButton = ThemeManager.createDangerButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        
        JButton addButton = ThemeManager.createSuccessButton("Add Task");
        addButton.addActionListener(e -> addTask());
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(addButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Validate and add the task.
     */
    private void addTask() {
        // Validate title
        String title = titleField.getText().trim();
        if (title.isEmpty()) {
            ThemeManager.showMessage(this, "Task title is required.", 
                                   "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate due date if provided
        LocalDateTime dueDate = null;
        String dueDateText = dueDateField.getText().trim();
        if (!dueDateText.isEmpty()) {
            try {
                dueDate = LocalDateTime.parse(dueDateText, formatter);
            } catch (DateTimeParseException e) {
                ThemeManager.showMessage(this, 
                    "Invalid date format. Please use: yyyy-MM-dd HH:mm", 
                    "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        // Add task
        String description = descriptionArea.getText().trim();
        String priority = (String) priorityCombo.getSelectedItem();
        String category = (String) categoryCombo.getSelectedItem();
        
        taskManager.addTask(title, description, priority, category, dueDate);
        
        ThemeManager.showMessage(this, "Task added successfully!", 
                               "Success", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}