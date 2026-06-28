package com.vibecoding.astraplanner.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Root application state stored on disk.
 */
public class PlannerData {
    private final List<TaskItem> tasks = new ArrayList<>();
    private final List<FocusSession> sessions = new ArrayList<>();
    private final List<JournalEntry> journalEntries = new ArrayList<>();
    private String profileName = "Student Designer";
    private String themeMood = "Aurora";
    private LocalDate currentWeek = LocalDate.now();

    public List<TaskItem> getTasks() {
        return tasks;
    }

    public List<FocusSession> getSessions() {
        return sessions;
    }

    public List<JournalEntry> getJournalEntries() {
        return journalEntries;
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public String getThemeMood() {
        return themeMood;
    }

    public void setThemeMood(String themeMood) {
        this.themeMood = themeMood;
    }

    public LocalDate getCurrentWeek() {
        return currentWeek;
    }

    public void setCurrentWeek(LocalDate currentWeek) {
        this.currentWeek = currentWeek;
    }
}
