package com.vibecoding.astraplanner.ui;

import com.vibecoding.astraplanner.controller.ApplicationController;
import com.vibecoding.astraplanner.model.PriorityLevel;
import com.vibecoding.astraplanner.model.TaskItem;
import com.vibecoding.astraplanner.model.TaskStatus;
import com.vibecoding.astraplanner.util.Dialogs;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;

/**
 * Task management window with validation and table display.
 */
public class TaskBoardFrame extends AppFrame {
    public TaskBoardFrame(ApplicationController controller) {
        super("Astra Planner - Task Board");
        add(NavigationPanel.create(controller, "Task Board"), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        content.add(Theme.createGradientHero("Task Board", "Structured priorities, input validation, and instant feedback for every action."), BorderLayout.NORTH);

        JTable table = new JTable(buildModel(controller));
        Theme.styleTable(table);
        JScrollPane tableScroll = new JScrollPane(table);
        Theme.styleScrollPane(tableScroll);

        JPanel formCard = Theme.createCard();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));

        JTextField titleField = new JTextField();
        JTextField categoryField = new JTextField();
        JComboBox<PriorityLevel> priorityBox = new JComboBox<>(PriorityLevel.values());
        JComboBox<TaskStatus> statusBox = new JComboBox<>(TaskStatus.values());
        JTextField dueDateField = new JTextField(LocalDate.now().plusDays(1).toString());
        JSpinner effortSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        JTextArea notesArea = Theme.styleTextArea(new JTextArea(5, 20));
        Theme.styleInput(titleField);
        Theme.styleInput(categoryField);
        Theme.styleInput(dueDateField);
        Theme.styleComboBox(priorityBox);
        Theme.styleComboBox(statusBox);
        Theme.styleInput(((JSpinner.DefaultEditor) effortSpinner.getEditor()).getTextField());
        effortSpinner.setBorder(BorderFactory.createEmptyBorder());
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                populateFormFromSelection(table, controller, titleField, categoryField, priorityBox, statusBox,
                        dueDateField, effortSpinner, notesArea);
            }
        });

        JScrollPane notesScroll = new JScrollPane(notesArea);
        Theme.styleScrollPane(notesScroll);

        formCard.add(field("Title", titleField));
        formCard.add(field("Category", categoryField));
        formCard.add(field("Priority", priorityBox));
        formCard.add(field("Status", statusBox));
        formCard.add(field("Due Date (YYYY-MM-DD)", dueDateField));
        formCard.add(field("Effort Hours", effortSpinner));
        formCard.add(field("Notes", notesScroll));

        JButton addButton = Theme.createPrimaryButton("Add Task");
        JButton completeButton = Theme.createPrimaryButton("Mark Completed");

        addButton.addActionListener(event -> {
            try {
                String title = titleField.getText().trim();
                String category = categoryField.getText().trim();
                String notes = notesArea.getText().trim();
                if (title.isEmpty() || category.isEmpty() || notes.isEmpty()) {
                    Dialogs.error(this, "Title, category, and notes are required.");
                    return;
                }
                LocalDate dueDate = LocalDate.parse(dueDateField.getText().trim());
                int effortHours = ((Number) effortSpinner.getValue()).intValue();
                controller.addTask(new TaskItem(title, category,
                        (PriorityLevel) priorityBox.getSelectedItem(),
                        (TaskStatus) statusBox.getSelectedItem(),
                        dueDate, effortHours, notes));
                refreshTable(table, controller);
                int lastRow = table.getRowCount() - 1;
                if (lastRow >= 0) {
                    table.setRowSelectionInterval(lastRow, lastRow);
                }
                if (controller.saveDataSilently(this, "Auto-save failed after adding the task: ")) {
                    Dialogs.info(this, "Task added successfully.");
                }
            } catch (Exception exception) {
                Dialogs.error(this, "Unable to add task. Check the date format and required fields.");
            }
        });

        completeButton.addActionListener(event -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow < 0) {
                Dialogs.error(this, "Please select a task from the table first.");
                return;
            }
            TaskItem selectedTask = controller.getPlannerData().getTasks().get(selectedRow);
            selectedTask.setStatus(TaskStatus.COMPLETED);
            refreshTable(table, controller);
            if (selectedRow < table.getRowCount()) {
                table.setRowSelectionInterval(selectedRow, selectedRow);
            }
            if (controller.saveDataSilently(this, "Auto-save failed after updating the task: ")) {
                Dialogs.info(this, "Selected task marked as completed.");
            }
        });

        JPanel buttonRow = new JPanel(new GridLayout(1, 2, 10, 10));
        buttonRow.setOpaque(false);
        buttonRow.add(addButton);
        buttonRow.add(completeButton);
        formCard.add(Box.createVerticalStrut(12));
        formCard.add(buttonRow);

        JPanel body = new JPanel(new GridLayout(1, 2, 18, 18));
        body.setOpaque(false);
        body.add(tableScroll);
        body.add(formCard);
        content.add(body, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);
    }

    private DefaultTableModel buildModel(ApplicationController controller) {
        String[] columns = {"Title", "Category", "Priority", "Status", "Due", "Hours"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (TaskItem task : controller.getPlannerData().getTasks()) {
            model.addRow(new Object[]{task.getTitle(), task.getCategory(), task.getPriority(), task.getStatus(), task.getDueDate(), task.getEffortHours()});
        }
        return model;
    }

    private void refreshTable(JTable table, ApplicationController controller) {
        table.setModel(buildModel(controller));
        Theme.styleTable(table);
    }

    private void populateFormFromSelection(JTable table, ApplicationController controller,
                                           JTextField titleField, JTextField categoryField,
                                           JComboBox<PriorityLevel> priorityBox, JComboBox<TaskStatus> statusBox,
                                           JTextField dueDateField, JSpinner effortSpinner, JTextArea notesArea) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow < 0 || selectedRow >= controller.getPlannerData().getTasks().size()) {
            return;
        }
        TaskItem selectedTask = controller.getPlannerData().getTasks().get(selectedRow);
        titleField.setText(selectedTask.getTitle());
        categoryField.setText(selectedTask.getCategory());
        priorityBox.setSelectedItem(selectedTask.getPriority());
        statusBox.setSelectedItem(selectedTask.getStatus());
        dueDateField.setText(selectedTask.getDueDate().toString());
        effortSpinner.setValue(selectedTask.getEffortHours());
        notesArea.setText(selectedTask.getNotes());
        notesArea.setCaretPosition(0);
    }

    private JPanel field(String labelText, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        JLabel label = new JLabel(labelText);
        label.setForeground(Theme.TEXT_SECONDARY);
        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }
}
