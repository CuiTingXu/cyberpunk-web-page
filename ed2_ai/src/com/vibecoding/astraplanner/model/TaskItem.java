package com.vibecoding.astraplanner.model;

import java.time.LocalDate;

/**
 * Main task entity shown across the planner.
 */
public class TaskItem {
    private String title;
    private String category;
    private PriorityLevel priority;
    private TaskStatus status;
    private LocalDate dueDate;
    private int effortHours;
    private String notes;

    public TaskItem() {
    }

    public TaskItem(String title, String category, PriorityLevel priority, TaskStatus status,
                    LocalDate dueDate, int effortHours, String notes) {
        this.title = title;
        this.category = category;
        this.priority = priority;
        this.status = status;
        this.dueDate = dueDate;
        this.effortHours = effortHours;
        this.notes = notes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public PriorityLevel getPriority() {
        return priority;
    }

    public void setPriority(PriorityLevel priority) {
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public int getEffortHours() {
        return effortHours;
    }

    public void setEffortHours(int effortHours) {
        this.effortHours = effortHours;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
