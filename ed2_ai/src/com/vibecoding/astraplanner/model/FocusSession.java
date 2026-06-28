package com.vibecoding.astraplanner.model;

import java.time.LocalDateTime;

/**
 * Focus work session summary.
 */
public class FocusSession {
    private String taskTitle;
    private int durationMinutes;
    private int energyScore;
    private LocalDateTime finishedAt;

    public FocusSession() {
    }

    public FocusSession(String taskTitle, int durationMinutes, int energyScore, LocalDateTime finishedAt) {
        this.taskTitle = taskTitle;
        this.durationMinutes = durationMinutes;
        this.energyScore = energyScore;
        this.finishedAt = finishedAt;
    }

    public String getTaskTitle() {
        return taskTitle;
    }

    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getEnergyScore() {
        return energyScore;
    }

    public void setEnergyScore(int energyScore) {
        this.energyScore = energyScore;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }
}
