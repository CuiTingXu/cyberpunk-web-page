package com.vibecoding.astraplanner.controller;

import com.vibecoding.astraplanner.model.FocusSession;
import com.vibecoding.astraplanner.model.JournalEntry;
import com.vibecoding.astraplanner.model.PlannerData;
import com.vibecoding.astraplanner.model.TaskItem;
import com.vibecoding.astraplanner.persistence.DataStore;
import com.vibecoding.astraplanner.ui.AnalyticsFrame;
import com.vibecoding.astraplanner.ui.AppFrame;
import com.vibecoding.astraplanner.ui.DashboardFrame;
import com.vibecoding.astraplanner.ui.FocusTimerFrame;
import com.vibecoding.astraplanner.ui.JournalFrame;
import com.vibecoding.astraplanner.ui.TaskBoardFrame;
import com.vibecoding.astraplanner.ui.Theme;
import com.vibecoding.astraplanner.util.Dialogs;

import javax.swing.JFrame;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Coordinates shared state, navigation and persistence.
 */
public class ApplicationController {
    private final DataStore dataStore;
    private PlannerData plannerData;
    private JFrame currentFrame;

    public ApplicationController(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public void start() {
        try {
            plannerData = dataStore.load();
            Theme.setMood(plannerData.getThemeMood());
            Theme.applyGlobalDefaults();
            openDashboard();
        } catch (IOException exception) {
            plannerData = new PlannerData();
            Theme.setMood(plannerData.getThemeMood());
            Theme.applyGlobalDefaults();
            Dialogs.error(null, "Failed to load saved data. A fresh workspace will be used.\n" + exception.getMessage());
            openDashboard();
        }
    }

    public PlannerData getPlannerData() {
        return plannerData;
    }

    public void openDashboard() {
        showFrame(new DashboardFrame(this));
    }

    public void openTaskBoard() {
        showFrame(new TaskBoardFrame(this));
    }

    public void openFocusTimer() {
        showFrame(new FocusTimerFrame(this));
    }

    public void openJournal() {
        showFrame(new JournalFrame(this));
    }

    public void openAnalytics() {
        showFrame(new AnalyticsFrame(this));
    }

    public void addTask(TaskItem taskItem) {
        plannerData.getTasks().add(taskItem);
    }

    public void addSession(String title, int durationMinutes, int energyScore) {
        plannerData.getSessions().add(new FocusSession(title, durationMinutes, energyScore, LocalDateTime.now()));
    }

    public void addJournalEntry(JournalEntry entry) {
        plannerData.getJournalEntries().add(entry);
    }

    public void saveData(JFrame parent) {
        try {
            dataStore.save(plannerData);
            Dialogs.info(parent, "Data saved successfully to local storage.");
        } catch (IOException exception) {
            Dialogs.error(parent, "Save failed: " + exception.getMessage());
        }
    }

    public boolean saveDataSilently(JFrame parent, String failurePrefix) {
        try {
            dataStore.save(plannerData);
            return true;
        } catch (IOException exception) {
            Dialogs.error(parent, failurePrefix + exception.getMessage());
            return false;
        }
    }

    public void reloadData(JFrame parent) {
        try {
            plannerData = dataStore.load();
            Theme.setMood(plannerData.getThemeMood());
            Theme.applyGlobalDefaults();
            Dialogs.info(parent, "Data loaded successfully from local storage.");
        } catch (IOException exception) {
            Dialogs.error(parent, "Load failed: " + exception.getMessage());
        }
    }

    private void showFrame(JFrame frame) {
        JFrame previousFrame = currentFrame;
        currentFrame = frame;
        AppFrame.playTransition(previousFrame, frame);
    }
}
