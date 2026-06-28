package com.taskmanager.ui;

import com.taskmanager.model.Task;
import com.taskmanager.model.TaskManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * EditTaskWindow - Window for editing existing tasks.
 * Pre-populates form with current task data.
 */
public class EditTaskWindow extends JDialog {
    private TaskManager taskManager;
    private Task task;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JComboBox<String> priorityCombo;
    private JComboBox<String> categoryCombo;
    private JTextField dueDateField;
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    public EditTaskWindow(JFrame parent, Task task) {
        super(parent, "// EDIT TASK", true);
        this.task = task;
        taskManager = TaskManager.getInstance();
        initializeUI();
        populateFields();
    }
    
    /**
     * Initialize the Edit Task window UI.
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
        JLabel headerLabel = ThemeManager.createLabel("// EDIT TASK", ThemeManager.SUBTITLE_FONT);
        headerLabel.setForeground(ThemeManager.NEON_ORANGE);
        headerPanel.add(headerLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Form panel
        JPanel formPanel = ThemeManager.createCardPanel();
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Task ID display
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(ThemeManager.createLabel("Task ID:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1;
        JLabel idLabel = ThemeManager.createLabel(task.getId(), ThemeManager.BODY_FONT);
        formPanel.add(idLabel, gbc);
        
        // Title field
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(ThemeManager.createLabel("Title *:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        titleField = ThemeManager.createTextField(20);
        formPanel.add(titleField, gbc);
        
        // Description field
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(ThemeManager.createLabel("Description:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
        descriptionArea = ThemeManager.createTextArea(4, 20);
        JScrollPane descScrollPane = new JScrollPane(descriptionArea);
        descScrollPane.setPreferredSize(new Dimension(250, 80));
        formPanel.add(descScrollPane, gbc);
        
        // Priority combo
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(ThemeManager.createLabel("Priority:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1;
        priorityCombo = ThemeManager.createComboBox(new String[]{"LOW", "MEDIUM", "HIGH"});
        formPanel.add(priorityCombo, gbc);
        
        // Category combo
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(ThemeManager.createLabel("Category:", ThemeManager.BODY_FONT), gbc);
        
        gbc.gridx = 1;
        categoryCombo = ThemeManager.createComboBox(new String[]{"PERSONAL", "WORK", "STUDY"});
        formPanel.add(categoryCombo, gbc);
        
        // Due date field
        gbc.gridx = 0; gbc.gridy = 5;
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
        
        JButton saveButton = ThemeManager.createSuccessButton("Save Changes");
        saveButton.addActionListener(e -> saveTask());
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(saveButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Populate form fields with existing task data.
     */
    private void populateFields() {
        titleField.setText(task.getTitle());
        descriptionArea.setText(task.getDescription());
        priorityCombo.setSelectedItem(task.getPriority());
        categoryCombo.setSelectedItem(task.getCategory());
        
        if (task.getDueDate() != null) {
            dueDateField.setText(task.getDueDate().format(formatter));
        }
    }
    
    /**
     * Validate and save the updated task.
     */
    private void saveTask() {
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
        
        // Save task
        String description = descriptionArea.getText().trim();
        String priority = (String) priorityCombo.getSelectedItem();
        String category = (String) categoryCombo.getSelectedItem();
        
        taskManager.updateTask(task.getId(), title, description, priority, category, dueDate);
        
        ThemeManager.showMessage(this, "Task updated successfully!", 
                               "Success", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}