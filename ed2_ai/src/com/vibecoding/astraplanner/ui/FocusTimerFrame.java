package com.vibecoding.astraplanner.ui;

import com.vibecoding.astraplanner.controller.ApplicationController;
import com.vibecoding.astraplanner.util.Dialogs;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.Timer;
import javax.swing.JTextField;
import java.awt.Toolkit;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/**
 * Focus session logging window.
 */
public class FocusTimerFrame extends AppFrame {
    private Timer countdownTimer;
    private int remainingSeconds;
    private int configuredMinutes;

    public FocusTimerFrame(ApplicationController controller) {
        super("Astra Planner - Focus Timer");
        add(NavigationPanel.create(controller, "Focus Timer"), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        content.add(Theme.createGradientHero("Focus Timer", "Track deep work sessions with quality scoring and progress feedback."), BorderLayout.NORTH);

        JPanel main = new JPanel(new GridLayout(1, 2, 18, 18));
        main.setOpaque(false);

        JPanel form = Theme.createCard();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        JTextField taskField = new JTextField();
        Theme.styleInput(taskField);
        JSpinner durationSpinner = new JSpinner(new SpinnerNumberModel(25, 1, 240, 1));
        Theme.styleInput(((JSpinner.DefaultEditor) durationSpinner.getEditor()).getTextField());
        durationSpinner.setBorder(BorderFactory.createEmptyBorder());
        JSlider energySlider = new JSlider(1, 10, 8);
        energySlider.setOpaque(false);
        energySlider.setForeground(Theme.TEXT_SECONDARY);
        energySlider.setBackground(Theme.SURFACE);
        energySlider.setPaintLabels(true);
        energySlider.setPaintTicks(true);
        energySlider.setMajorTickSpacing(1);
        configuredMinutes = ((Number) durationSpinner.getValue()).intValue();
        remainingSeconds = configuredMinutes * 60;
        JLabel countdownLabel = new JLabel(formatDuration(remainingSeconds));
        countdownLabel.setFont(Theme.DISPLAY_FONT.deriveFont(32f));
        countdownLabel.setForeground(Theme.TEXT_HIGHLIGHT);
        durationSpinner.addChangeListener(event -> {
            if (!countdownTimer.isRunning()) {
                configuredMinutes = ((Number) durationSpinner.getValue()).intValue();
                remainingSeconds = configuredMinutes * 60;
                countdownLabel.setText(formatDuration(remainingSeconds));
            }
        });
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setString("Ready to start a minute-accurate sprint");
        progressBar.setForeground(Theme.ACCENT);
        progressBar.setBackground(Theme.SURFACE_ALT);
        progressBar.setBorder(new ThemeBorderProxy());

        countdownTimer = new Timer(1000, event -> {
            if (remainingSeconds > 0) {
                remainingSeconds--;
                countdownLabel.setText(formatDuration(remainingSeconds));
                int elapsedSeconds = (configuredMinutes * 60) - remainingSeconds;
                int progress = configuredMinutes == 0 ? 0 : Math.min(100, (elapsedSeconds * 100) / (configuredMinutes * 60));
                progressBar.setValue(progress);
                progressBar.setString("Countdown running - " + remainingSeconds / 60 + " min " + remainingSeconds % 60 + " sec left");
            }
            if (remainingSeconds <= 0) {
                countdownTimer.stop();
                progressBar.setValue(100);
                progressBar.setString("Time is up - reminder triggered");
                Toolkit.getDefaultToolkit().beep();
                Dialogs.info(this, "Focus session time is up. Please wrap up or log the session.");
            }
        });

        form.add(labeled("Task Title", taskField));
        form.add(labeled("Duration (minutes, precise to 1 min)", durationSpinner));
        form.add(labeled("Energy Score", energySlider));
        form.add(labeled("Countdown", countdownLabel));
        form.add(Box.createVerticalStrut(8));
        form.add(progressBar);
        form.add(Box.createVerticalStrut(12));

        JButton startButton = Theme.createPrimaryButton("Start Timer");
        JButton stopButton = Theme.createSecondaryButton("Pause Timer");
        JButton resetButton = Theme.createSecondaryButton("Reset");
        JButton logButton = Theme.createPrimaryButton("Log Session");
        JButton saveButton = Theme.createSecondaryButton("Save To File");
        startButton.addActionListener(event -> {
            String taskTitle = taskField.getText().trim();
            if (taskTitle.isEmpty()) {
                Dialogs.error(this, "Task title is required before starting the focus timer.");
                return;
            }
            if (!countdownTimer.isRunning()) {
                configuredMinutes = ((Number) durationSpinner.getValue()).intValue();
                if (progressBar.getValue() == 0 || remainingSeconds <= 0) {
                    remainingSeconds = configuredMinutes * 60;
                    countdownLabel.setText(formatDuration(remainingSeconds));
                }
                progressBar.setString("Countdown running - " + configuredMinutes + " minute sprint");
                countdownTimer.start();
            }
        });
        stopButton.addActionListener(event -> {
            if (countdownTimer.isRunning()) {
                countdownTimer.stop();
                progressBar.setString("Countdown paused at " + formatDuration(remainingSeconds));
            }
        });
        resetButton.addActionListener(event -> {
            countdownTimer.stop();
            configuredMinutes = ((Number) durationSpinner.getValue()).intValue();
            remainingSeconds = configuredMinutes * 60;
            countdownLabel.setText(formatDuration(remainingSeconds));
            progressBar.setValue(0);
            progressBar.setString("Timer reset for a " + configuredMinutes + "-minute sprint");
        });
        logButton.addActionListener(event -> {
            String taskTitle = taskField.getText().trim();
            if (taskTitle.isEmpty()) {
                Dialogs.error(this, "Task title is required before logging a focus session.");
                return;
            }
            int durationMinutes = ((Number) durationSpinner.getValue()).intValue();
            controller.addSession(taskTitle, durationMinutes, energySlider.getValue());
            progressBar.setValue(100);
            progressBar.setString("Session captured successfully");
            Dialogs.info(this, "Focus session recorded.");
        });
        saveButton.addActionListener(event -> controller.saveData(this));
        JPanel actionRow = new JPanel(new GridLayout(1, 3, 10, 10));
        actionRow.setOpaque(false);
        actionRow.add(startButton);
        actionRow.add(stopButton);
        actionRow.add(resetButton);
        form.add(actionRow);
        form.add(Box.createVerticalStrut(10));
        form.add(logButton);
        form.add(Box.createVerticalStrut(10));
        form.add(saveButton);

        JPanel insight = Theme.createCard();
        insight.setLayout(new BoxLayout(insight, BoxLayout.Y_AXIS));
        JLabel heading = new JLabel("Focus Strategy");
        heading.setFont(Theme.TITLE_FONT.deriveFont(20f));
        insight.add(heading);
        insight.add(Box.createVerticalStrut(12));
        insight.add(new JLabel("• Lock onto one mission-critical task."));
        insight.add(Box.createVerticalStrut(8));
        insight.add(new JLabel("• Capture energy so analytics stays meaningful."));
        insight.add(Box.createVerticalStrut(8));
        insight.add(new JLabel("• Save after each sprint to preserve momentum."));
        insight.add(Box.createVerticalGlue());

        main.add(form);
        main.add(insight);
        content.add(main, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);
    }

    @Override
    public void dispose() {
        if (countdownTimer != null) {
            countdownTimer.stop();
        }
        super.dispose();
    }

    private String formatDuration(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    private JPanel labeled(String title, JComponent component) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        JLabel label = new JLabel(title);
        label.setForeground(Theme.TEXT_SECONDARY);
        panel.add(label, BorderLayout.NORTH);
        panel.add(component, BorderLayout.CENTER);
        return panel;
    }

    private static final class ThemeBorderProxy extends javax.swing.border.EmptyBorder {
        private ThemeBorderProxy() {
            super(2, 2, 2, 2);
        }
    }
}
