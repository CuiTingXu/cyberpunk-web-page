package com.taskmanager.ui;

import com.taskmanager.model.Task;
import com.taskmanager.model.TaskManager;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * MainWindow - The main application window showing task list and statistics.
 * This is the entry point for the user interface.
 */
public class MainWindow implements TaskManager.TaskChangeListener {
    private JFrame frame;
    private TaskManager taskManager;
    private JTable taskTable;
    private DefaultTableModel tableModel;
    private JLabel statsLabel;
    private JLabel pendingLabel;
    private JLabel completedLabel;
    private JLabel highPriorityLabel;
    
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    public MainWindow() {
        taskManager = TaskManager.getInstance();
        taskManager.addListener(this);
        initializeUI();
        refreshTaskList();
        updateStatistics();
    }
    
    /**
     * Initialize the main window UI components.
     */
    private void initializeUI() {
        frame = ThemeManager.createMainFrame("TASK MANAGER // CYBERPUNK EDITION");
        
        // Main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(ThemeManager.BG_DARK);
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Header panel
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Content panel (table + sidebar)
        JPanel contentPanel = new JPanel(new BorderLayout(15, 0));
        contentPanel.setBackground(ThemeManager.BG_DARK);
        
        // Task table
        contentPanel.add(createTablePanel(), BorderLayout.CENTER);
        
        // Sidebar with stats and quick actions
        contentPanel.add(createSidebarPanel(), BorderLayout.EAST);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Footer panel
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        
        frame.add(mainPanel);
    }
    
    /**
     * Create the header panel with title and main action buttons.
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // 渐变背景
                GradientPaint gradient = new GradientPaint(
                    0, 0, ThemeManager.BG_MEDIUM,
                    getWidth(), 0, ThemeManager.BG_PANEL
                );
                g2.setPaint(gradient);
                g2.fill(new java.awt.geom.RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 10, 10));
                g2.dispose();
            }
        };
        headerPanel.setBorder(new EmptyBorder(15, 25, 15, 25));
        
        // Title - 橙色LED灯管风格
        JLabel titleLabel = ThemeManager.createLabel("// TASK MANAGER", ThemeManager.TITLE_FONT);
        titleLabel.setForeground(ThemeManager.NEON_ORANGE);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        // Navigation buttons
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        navPanel.setOpaque(false);
        
        JButton addButton = ThemeManager.createPrimaryButton("+ NEW TASK");
        addButton.addActionListener(e -> openAddTaskWindow());
        
        JButton settingsButton = ThemeManager.createPrimaryButton("SETTINGS");
        settingsButton.addActionListener(e -> openSettingsWindow());
        
        JButton aboutButton = ThemeManager.createPrimaryButton("ABOUT");
        aboutButton.addActionListener(e -> openAboutWindow());
        
        navPanel.add(addButton);
        navPanel.add(settingsButton);
        navPanel.add(aboutButton);
        
        headerPanel.add(navPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    /**
     * Create the task table panel.
     */
    private JPanel createTablePanel() {
        JPanel tablePanel = ThemeManager.createCardPanel();
        tablePanel.setLayout(new BorderLayout());
        
        // Table model
        String[] columns = {"ID", "Title", "Category", "Priority", "Due Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        taskTable = new JTable(tableModel) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(ThemeManager.BG_DARK);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        taskTable.setFont(ThemeManager.BODY_FONT);
        taskTable.setRowHeight(38);
        taskTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskTable.setGridColor(new Color(60, 30, 100));
        taskTable.setBackground(ThemeManager.BG_DARK);
        taskTable.setForeground(ThemeManager.TEXT_PRIMARY);
        taskTable.setSelectionBackground(ThemeManager.BG_PANEL);
        taskTable.setSelectionForeground(ThemeManager.NEON_CYAN);
        taskTable.getTableHeader().setFont(ThemeManager.BUTTON_FONT);
        taskTable.getTableHeader().setBackground(ThemeManager.BG_MEDIUM);
        taskTable.getTableHeader().setForeground(ThemeManager.NEON_ORANGE);
        taskTable.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ThemeManager.NEON_PURPLE));
        
        // Set column widths
        taskTable.getColumnModel().getColumn(0).setPreferredWidth(80);  // ID
        taskTable.getColumnModel().getColumn(1).setPreferredWidth(200); // Title
        taskTable.getColumnModel().getColumn(2).setPreferredWidth(100); // Category
        taskTable.getColumnModel().getColumn(3).setPreferredWidth(80);  // Priority
        taskTable.getColumnModel().getColumn(4).setPreferredWidth(120); // Due Date
        taskTable.getColumnModel().getColumn(5).setPreferredWidth(80);  // Status
        
        // Custom cell renderer for priority colors
        taskTable.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected && value != null) {
                    c.setBackground(ThemeManager.getPriorityColor(value.toString()));
                    c.setForeground(Color.WHITE);
                    setHorizontalAlignment(CENTER);
                }
                return c;
            }
        });
        
        // Custom cell renderer for status
        taskTable.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected && value != null) {
                    if ("Completed".equals(value.toString())) {
                        c.setBackground(ThemeManager.SUCCESS_COLOR);
                    } else {
                        c.setBackground(ThemeManager.WARNING_COLOR);
                    }
                    c.setForeground(Color.WHITE);
                    setHorizontalAlignment(CENTER);
                }
                return c;
            }
        });
        
        // Double-click to edit
        taskTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    editSelectedTask();
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(taskTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(ThemeManager.BG_DARK);
        scrollPane.getViewport().setForeground(ThemeManager.TEXT_PRIMARY);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Action buttons below table
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        actionPanel.setOpaque(false);
        
        JButton editButton = ThemeManager.createPrimaryButton("Edit");
        editButton.addActionListener(e -> editSelectedTask());
        
        JButton deleteButton = ThemeManager.createDangerButton("Delete");
        deleteButton.addActionListener(e -> deleteSelectedTask());
        
        JButton completeButton = ThemeManager.createSuccessButton("Toggle Complete");
        completeButton.addActionListener(e -> toggleSelectedTask());
        
        JButton refreshButton = ThemeManager.createPrimaryButton("Refresh");
        refreshButton.addActionListener(e -> {
            refreshTaskList();
            updateStatistics();
        });
        
        actionPanel.add(editButton);
        actionPanel.add(deleteButton);
        actionPanel.add(completeButton);
        actionPanel.add(refreshButton);
        
        tablePanel.add(actionPanel, BorderLayout.SOUTH);
        
        return tablePanel;
    }
    
    /**
     * Create the sidebar panel with statistics and filters.
     */
    private JPanel createSidebarPanel() {
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setPreferredSize(new Dimension(220, 0));
        sidebarPanel.setOpaque(false);
        
        // Statistics card
        JPanel statsCard = ThemeManager.createCardPanel();
        statsCard.setLayout(new BoxLayout(statsCard, BoxLayout.Y_AXIS));
        statsCard.setMaximumSize(new Dimension(220, 200));
        
        JLabel statsTitle = ThemeManager.createLabel("Statistics", ThemeManager.SUBTITLE_FONT);
        statsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(statsTitle);
        statsCard.add(Box.createVerticalStrut(15));
        
        statsLabel = ThemeManager.createLabel("Total: 0", ThemeManager.BODY_FONT);
        statsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(statsLabel);
        statsCard.add(Box.createVerticalStrut(8));
        
        pendingLabel = ThemeManager.createLabel("Pending: 0", ThemeManager.BODY_FONT);
        pendingLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(pendingLabel);
        statsCard.add(Box.createVerticalStrut(8));
        
        completedLabel = ThemeManager.createLabel("Completed: 0", ThemeManager.BODY_FONT);
        completedLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(completedLabel);
        statsCard.add(Box.createVerticalStrut(8));
        
        highPriorityLabel = ThemeManager.createLabel("High Priority: 0", ThemeManager.BODY_FONT);
        highPriorityLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statsCard.add(highPriorityLabel);
        
        sidebarPanel.add(statsCard);
        sidebarPanel.add(Box.createVerticalStrut(15));
        
        // Filter card
        JPanel filterCard = ThemeManager.createCardPanel();
        filterCard.setLayout(new BoxLayout(filterCard, BoxLayout.Y_AXIS));
        filterCard.setMaximumSize(new Dimension(220, 250));
        
        JLabel filterTitle = ThemeManager.createLabel("Filters", ThemeManager.SUBTITLE_FONT);
        filterTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        filterCard.add(filterTitle);
        filterCard.add(Box.createVerticalStrut(15));
        
        JButton allButton = ThemeManager.createPrimaryButton("All Tasks");
        allButton.setMaximumSize(new Dimension(180, 35));
        allButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        allButton.addActionListener(e -> filterTasks("ALL"));
        filterCard.add(allButton);
        filterCard.add(Box.createVerticalStrut(8));
        
        JButton pendingButton = ThemeManager.createPrimaryButton("Pending");
        pendingButton.setMaximumSize(new Dimension(180, 35));
        pendingButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        pendingButton.addActionListener(e -> filterTasks("PENDING"));
        filterCard.add(pendingButton);
        filterCard.add(Box.createVerticalStrut(8));
        
        JButton completedButton = ThemeManager.createPrimaryButton("Completed");
        completedButton.setMaximumSize(new Dimension(180, 35));
        completedButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        completedButton.addActionListener(e -> filterTasks("COMPLETED"));
        filterCard.add(completedButton);
        filterCard.add(Box.createVerticalStrut(8));
        
        JButton highButton = ThemeManager.createDangerButton("High Priority");
        highButton.setMaximumSize(new Dimension(180, 35));
        highButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        highButton.addActionListener(e -> filterTasks("HIGH"));
        filterCard.add(highButton);
        
        sidebarPanel.add(filterCard);
        
        return sidebarPanel;
    }
    
    /**
     * Create the footer panel with status information.
     */
    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(
                    0, 0, ThemeManager.BG_MEDIUM,
                    getWidth(), 0, ThemeManager.BG_PANEL
                );
                g2.setPaint(gradient);
                g2.fill(new java.awt.geom.RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 8, 8));
                g2.dispose();
            }
        };
        footerPanel.setBorder(new EmptyBorder(8, 15, 8, 15));
        
        JLabel footerLabel = ThemeManager.createLabel(
            "[SYSTEM] v1.0 // Double-click to edit // Auto-save: ACTIVE", 
            ThemeManager.SMALL_FONT
        );
        footerLabel.setForeground(ThemeManager.NEON_CYAN);
        
        footerPanel.add(footerLabel);
        
        return footerPanel;
    }
    
    /**
     * Refresh the task table with current data.
     */
    public void refreshTaskList() {
        tableModel.setRowCount(0);
        List<Task> tasks = taskManager.getAllTasks();
        
        for (Task task : tasks) {
            Object[] row = {
                task.getId(),
                task.getTitle(),
                task.getCategory(),
                task.getPriority(),
                task.getDueDate() != null ? task.getDueDate().format(formatter) : "No due date",
                task.isCompleted() ? "Completed" : "Pending"
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Update statistics display.
     */
    private void updateStatistics() {
        int[] stats = taskManager.getStatistics();
        statsLabel.setText("Total: " + stats[0]);
        completedLabel.setText("Completed: " + stats[1]);
        pendingLabel.setText("Pending: " + stats[2]);
        highPriorityLabel.setText("High Priority: " + stats[3]);
    }
    
    /**
     * Filter tasks based on criteria.
     */
    private void filterTasks(String filter) {
        tableModel.setRowCount(0);
        List<Task> tasks;
        
        switch (filter) {
            case "PENDING":
                tasks = taskManager.getTasksByStatus(false);
                break;
            case "COMPLETED":
                tasks = taskManager.getTasksByStatus(true);
                break;
            case "HIGH":
                tasks = taskManager.getTasksByPriority("HIGH");
                break;
            default:
                tasks = taskManager.getAllTasks();
        }
        
        for (Task task : tasks) {
            Object[] row = {
                task.getId(),
                task.getTitle(),
                task.getCategory(),
                task.getPriority(),
                task.getDueDate() != null ? task.getDueDate().format(formatter) : "No due date",
                task.isCompleted() ? "Completed" : "Pending"
            };
            tableModel.addRow(row);
        }
    }
    
    /**
     * Open the Add Task window with animation.
     */
    private void openAddTaskWindow() {
        SwingUtilities.invokeLater(() -> {
            AddTaskWindow addWindow = new AddTaskWindow(frame);
            addWindow.setVisible(true);
            AnimationUtil.cyberpunkAppear(addWindow);
        });
    }
    
    /**
     * Open the Edit Task window for the selected task.
     */
    private void editSelectedTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            ThemeManager.showMessage(frame, "Please select a task to edit.", 
                                   "No Task Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String taskId = tableModel.getValueAt(selectedRow, 0).toString();
        Task task = taskManager.getTaskById(taskId);
        
        if (task != null) {
            SwingUtilities.invokeLater(() -> {
                EditTaskWindow editWindow = new EditTaskWindow(frame, task);
                editWindow.setVisible(true);
                AnimationUtil.cyberpunkAppear(editWindow);
            });
        }
    }
    
    /**
     * Delete the selected task.
     */
    private void deleteSelectedTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            ThemeManager.showMessage(frame, "Please select a task to delete.", 
                                   "No Task Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String taskId = tableModel.getValueAt(selectedRow, 0).toString();
        String taskTitle = tableModel.getValueAt(selectedRow, 1).toString();
        
        boolean confirmed = ThemeManager.showConfirmDialog(frame,
            "Are you sure you want to delete task: " + taskTitle + "?",
            "Confirm Deletion");
        
        if (confirmed) {
            taskManager.deleteTask(taskId);
            ThemeManager.showMessage(frame, "Task deleted successfully.", 
                                   "Task Deleted", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Toggle the completion status of the selected task.
     */
    private void toggleSelectedTask() {
        int selectedRow = taskTable.getSelectedRow();
        if (selectedRow == -1) {
            ThemeManager.showMessage(frame, "Please select a task to toggle.", 
                                   "No Task Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String taskId = tableModel.getValueAt(selectedRow, 0).toString();
        taskManager.toggleTask(taskId);
    }
    
    /**
     * Open the Settings window with animation.
     */
    private void openSettingsWindow() {
        SwingUtilities.invokeLater(() -> {
            SettingsWindow settingsWindow = new SettingsWindow(frame);
            settingsWindow.setVisible(true);
            AnimationUtil.cyberpunkAppear(settingsWindow);
        });
    }
    
    /**
     * Open the About window with animation.
     */
    private void openAboutWindow() {
        SwingUtilities.invokeLater(() -> {
            AboutWindow aboutWindow = new AboutWindow(frame);
            aboutWindow.setVisible(true);
            AnimationUtil.fadeIn(aboutWindow);
        });
    }
    
    /**
     * Show the main window.
     */
    public void show() {
        frame.setVisible(true);
    }
    
    @Override
    public void onTaskChanged(String type) {
        SwingUtilities.invokeLater(() -> {
            refreshTaskList();
            updateStatistics();
        });
    }
}