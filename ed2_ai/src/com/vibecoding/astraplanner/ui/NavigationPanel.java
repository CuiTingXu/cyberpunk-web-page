package com.vibecoding.astraplanner.ui;

import com.vibecoding.astraplanner.controller.ApplicationController;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Dimension;

/**
 * Shared navigation rail used across windows.
 */
public final class NavigationPanel {
    private NavigationPanel() {
    }

    public static JPanel create(ApplicationController controller, String currentView) {
        JPanel panel = Theme.createCard();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(230, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(22, 16, 22, 16));

        JLabel brand = new JLabel("ASTRA // GRID");
        brand.setFont(Theme.DISPLAY_FONT.deriveFont(24f));
        brand.setForeground(Theme.TEXT_HIGHLIGHT);
        panel.add(brand);
        panel.add(Box.createVerticalStrut(8));

        JLabel caption = new JLabel("NEON PLANNING SYSTEM");
        caption.setForeground(Theme.TEXT_HIGHLIGHT);
        panel.add(caption);
        panel.add(Box.createVerticalStrut(20));

        panel.add(createNavButton("Dashboard", currentView.equals("Dashboard"), controller::openDashboard));
        panel.add(Box.createVerticalStrut(10));
        panel.add(createNavButton("Task Board", currentView.equals("Task Board"), controller::openTaskBoard));
        panel.add(Box.createVerticalStrut(10));
        panel.add(createNavButton("Focus Timer", currentView.equals("Focus Timer"), controller::openFocusTimer));
        panel.add(Box.createVerticalStrut(10));
        panel.add(createNavButton("Journal", currentView.equals("Journal"), controller::openJournal));
        panel.add(Box.createVerticalStrut(10));
        panel.add(createNavButton("Analytics", currentView.equals("Analytics"), controller::openAnalytics));
        panel.add(Box.createVerticalGlue());

        JLabel status = new JLabel("1999 MODE // ONLINE");
        status.setForeground(Theme.TEXT_HIGHLIGHT);
        panel.add(status);
        return panel;
    }

    private static JButton createNavButton(String text, boolean active, Runnable action) {
        JButton button = active ? Theme.createPrimaryButton(text) : Theme.createSecondaryButton(text);
        button.setAlignmentX(JButton.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        button.addActionListener(event -> action.run());
        return button;
    }
}
