package com.taskmanager.model;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * TaskManager handles all task operations and file persistence.
 * Implements Observer pattern for UI updates.
 */
public class TaskManager {
    private static TaskManager instance;
    private List<Task> tasks;
    private List<TaskChangeListener> listeners;
    private static final String DATA_FILE = "tasks.dat";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    private TaskManager() {
        tasks = new ArrayList<>();
        listeners = new ArrayList<>();
        loadTasks();
    }
    
    /**
     * Singleton pattern - Get the single instance of TaskManager.
     * @return TaskManager instance
     */
    public static TaskManager getInstance() {
        if (instance == null) {
            instance = new TaskManager();
        }
        return instance;
    }
    
    /**
     * Add a task change listener.
     * @param listener The listener to add
     */
    public void addListener(TaskChangeListener listener) {
        listeners.add(listener);
    }
    
    /**
     * Remove a task change listener.
     * @param listener The listener to remove
     */
    public void removeListener(TaskChangeListener listener) {
        listeners.remove(listener);
    }
    
    /**
     * Notify all listeners of a task change.
     * @param type Type of change (ADD, UPDATE, DELETE, TOGGLE)
     */
    private void notifyListeners(String type) {
        for (TaskChangeListener listener : listeners) {
            listener.onTaskChanged(type);
        }
    }
    
    /**
     * Add a new task.
     * @param title Task title
     * @param description Task description
     * @param priority Task priority (LOW, MEDIUM, HIGH)
     * @param category Task category (PERSONAL, WORK, STUDY)
     * @param dueDate Task due date
     * @return The newly created task
     */
    public Task addTask(String title, String description, String priority, 
                        String category, LocalDateTime dueDate) {
        String id = UUID.randomUUID().toString().substring(0, 8);
        Task task = new Task(id, title, description, priority, category, 
                            false, LocalDateTime.now(), dueDate);
        tasks.add(task);
        saveTasks();
        notifyListeners("ADD");
        return task;
    }
    
    /**
     * Update an existing task.
     * @param id Task ID
     * @param title New title
     * @param description New description
     * @param priority New priority
     * @param category New category
     * @param dueDate New due date
     */
    public void updateTask(String id, String title, String description, 
                           String priority, String category, LocalDateTime dueDate) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setTitle(title);
                task.setDescription(description);
                task.setPriority(priority);
                task.setCategory(category);
                task.setDueDate(dueDate);
                saveTasks();
                notifyListeners("UPDATE");
                break;
            }
        }
    }
    
    /**
     * Delete a task by ID.
     * @param id Task ID to delete
     */
    public void deleteTask(String id) {
        tasks.removeIf(task -> task.getId().equals(id));
        saveTasks();
        notifyListeners("DELETE");
    }
    
    /**
     * Toggle task completion status.
     * @param id Task ID
     */
    public void toggleTask(String id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setCompleted(!task.isCompleted());
                saveTasks();
                notifyListeners("TOGGLE");
                break;
            }
        }
    }
    
    /**
     * Get all tasks.
     * @return List of all tasks
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
    
    /**
     * Get tasks filtered by completion status.
     * @param completed If true, return completed tasks; if false, return incomplete tasks
     * @return List of filtered tasks
     */
    public List<Task> getTasksByStatus(boolean completed) {
        List<Task> filtered = new ArrayList<>();
        for (Task task : tasks) {
            if (task.isCompleted() == completed) {
                filtered.add(task);
            }
        }
        return filtered;
    }
    
    /**
     * Get tasks filtered by priority.
     * @param priority Priority to filter by
     * @return List of filtered tasks
     */
    public List<Task> getTasksByPriority(String priority) {
        List<Task> filtered = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getPriority().equals(priority)) {
                filtered.add(task);
            }
        }
        return filtered;
    }
    
    /**
     * Get tasks filtered by category.
     * @param category Category to filter by
     * @return List of filtered tasks
     */
    public List<Task> getTasksByCategory(String category) {
        List<Task> filtered = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getCategory().equals(category)) {
                filtered.add(task);
            }
        }
        return filtered;
    }
    
    /**
     * Get a task by its ID.
     * @param id Task ID
     * @return Task object or null if not found
     */
    public Task getTaskById(String id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }
    
    /**
     * Get statistics about tasks.
     * @return Array containing [total, completed, pending, high priority]
     */
    public int[] getStatistics() {
        int total = tasks.size();
        int completed = 0;
        int pending = 0;
        int highPriority = 0;
        
        for (Task task : tasks) {
            if (task.isCompleted()) {
                completed++;
            } else {
                pending++;
            }
            if ("HIGH".equals(task.getPriority())) {
                highPriority++;
            }
        }
        
        return new int[]{total, completed, pending, highPriority};
    }
    
    /**
     * Save all tasks to file.
     */
    public void saveTasks() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(DATA_FILE))) {
            oos.writeObject(tasks);
            System.out.println("Tasks saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }
    
    /**
     * Load tasks from file.
     */
    @SuppressWarnings("unchecked")
    public void loadTasks() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No existing data file found. Starting with empty task list.");
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(DATA_FILE))) {
            tasks = (List<Task>) ois.readObject();
            System.out.println("Tasks loaded successfully. Total: " + tasks.size());
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
            tasks = new ArrayList<>();
        }
    }
    
    /**
     * Clear all tasks.
     */
    public void clearAllTasks() {
        tasks.clear();
        saveTasks();
        notifyListeners("DELETE");
    }
    
    /**
     * Interface for task change listeners.
     */
    public interface TaskChangeListener {
        void onTaskChanged(String type);
    }
}