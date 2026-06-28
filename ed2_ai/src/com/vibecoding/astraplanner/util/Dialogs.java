package com.vibecoding.astraplanner.util;

import javax.swing.JOptionPane;
import javax.swing.UIManager;
import java.awt.Component;
import com.vibecoding.astraplanner.ui.Theme;

/**
 * Consistent user feedback dialogs.
 */
public final class Dialogs {
    private Dialogs() {
    }

    public static void info(Component parent, String message) {
        applyDialogTheme();
        JOptionPane.showMessageDialog(parent, message, "Astra Planner", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void error(Component parent, String message) {
        applyDialogTheme();
        JOptionPane.showMessageDialog(parent, message, "Astra Planner", JOptionPane.ERROR_MESSAGE);
    }

    private static void applyDialogTheme() {
        UIManager.put("OptionPane.background", Theme.SURFACE_ALT);
        UIManager.put("Panel.background", Theme.SURFACE_ALT);
        UIManager.put("OptionPane.messageForeground", Theme.TEXT_PRIMARY);
        UIManager.put("Label.foreground", Theme.TEXT_PRIMARY);
    }
}
