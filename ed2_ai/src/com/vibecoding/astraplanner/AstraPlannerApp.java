package com.vibecoding.astraplanner;

import com.vibecoding.astraplanner.controller.ApplicationController;
import com.vibecoding.astraplanner.persistence.DataStore;
import com.vibecoding.astraplanner.ui.Theme;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Application entry point for the Astra Planner desktop app.
 */
public final class AstraPlannerApp {
    private AstraPlannerApp() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            installLookAndFeel();
            Theme.applyGlobalDefaults();
            DataStore dataStore = new DataStore();
            ApplicationController controller = new ApplicationController(dataStore);
            controller.start();
        });
    }

    private static void installLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
    }
}
