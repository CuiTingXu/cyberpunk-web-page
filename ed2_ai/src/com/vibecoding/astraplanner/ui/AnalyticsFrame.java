package com.vibecoding.astraplanner.ui;

import com.vibecoding.astraplanner.controller.ApplicationController;
import com.vibecoding.astraplanner.model.FocusSession;
import com.vibecoding.astraplanner.model.TaskItem;
import com.vibecoding.astraplanner.model.TaskStatus;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.DoubleSummaryStatistics;

/**
 * Lightweight analytics window summarizing planner activity.
 */
public class AnalyticsFrame extends AppFrame {
    public AnalyticsFrame(ApplicationController controller) {
        super("Astra Planner - Analytics");
        add(NavigationPanel.create(controller, "Analytics"), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 18, 18, 18));
        content.add(Theme.createGradientHero("Analytics", "Readable insights turn stored data into action-ready feedback."), BorderLayout.NORTH);

        long completedTasks = controller.getPlannerData().getTasks().stream().filter(task -> task.getStatus() == TaskStatus.COMPLETED).count();
        long activeTasks = controller.getPlannerData().getTasks().stream().filter(task -> task.getStatus() != TaskStatus.COMPLETED).count();
        DoubleSummaryStatistics focusStats = controller.getPlannerData().getSessions().stream()
                .mapToDouble(FocusSession::getDurationMinutes)
                .summaryStatistics();
        double avgEnergy = controller.getPlannerData().getSessions().stream().mapToInt(FocusSession::getEnergyScore).average().orElse(0);

        JPanel cards = new JPanel(new GridLayout(2, 2, 18, 18));
        cards.setOpaque(false);
        cards.add(card("Task Completion Rate", activeTasks + completedTasks == 0 ? "0%" : (completedTasks * 100 / (activeTasks + completedTasks)) + "%", "Completed tasks divided by all saved tasks. This is a statistic, not a teacher grade."));
        cards.add(card("Avg Focus Minutes", focusStats.getCount() == 0 ? "0 min" : String.format("%.0f min", focusStats.getAverage()), "Average duration from all logged focus sessions."));
        cards.add(card("Avg Energy Score", String.format("%.1f / 10", avgEnergy), "Average of the 1-10 energy slider chosen after each focus session."));
        cards.add(card("Recorded Sessions", String.valueOf(focusStats.getCount()), "Total number of saved focus timer logs."));

        JTextArea recommendations = Theme.styleTextArea(new JTextArea());
        recommendations.setEditable(false);
        recommendations.setText(buildRecommendations(controller));
        JScrollPane recommendationScroll = new JScrollPane(recommendations);
        Theme.styleScrollPane(recommendationScroll);

        JPanel notes = Theme.createCard();
        notes.setLayout(new BoxLayout(notes, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Analytics Rules");
        title.setFont(Theme.TITLE_FONT.deriveFont(20f));
        notes.add(title);
        notes.add(Box.createVerticalStrut(12));
        notes.add(recommendationScroll);

        JPanel body = new JPanel(new GridLayout(1, 2, 18, 18));
        body.setOpaque(false);
        body.add(cards);
        body.add(notes);
        content.add(body, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);
    }

    private JPanel card(String heading, String value, String note) {
        JPanel panel = Theme.createCard();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel h = new JLabel(heading);
        h.setForeground(Theme.TEXT_SECONDARY);
        JLabel v = new JLabel(value);
        v.setFont(Theme.DISPLAY_FONT.deriveFont(28f));
        v.setForeground(Theme.TEXT_HIGHLIGHT);
        JLabel n = new JLabel("<html><body style='width:220px'>" + note + "</body></html>");
        n.setForeground(Theme.TEXT_MUTED);
        panel.add(h);
        panel.add(Box.createVerticalStrut(8));
        panel.add(v);
        panel.add(Box.createVerticalStrut(8));
        panel.add(n);
        return panel;
    }

    private String buildRecommendations(ApplicationController controller) {
        StringBuilder builder = new StringBuilder();
        builder.append("How Analytics works:\n");
        builder.append("- Task Completion Rate = completed tasks / all tasks.\n");
        builder.append("- Avg Focus Minutes = average duration of saved focus sessions.\n");
        builder.append("- Avg Energy Score = average of the 1-10 energy slider.\n");
        builder.append("- Recorded Sessions = number of saved focus logs.\n\n");
        builder.append("This page shows statistics only. It does not score the assignment itself.\n\n");
        builder.append("Recommended actions:\n");
        for (TaskItem task : controller.getPlannerData().getTasks()) {
            builder.append("- ").append(task.getTitle()).append(" | ").append(task.getPriority())
                    .append(" | Due ").append(task.getDueDate()).append('\n');
        }
        builder.append("\n- Save after major planning changes to keep persistence reliable.\n");
        builder.append("- Use journal entries to show reflective iteration in the final submission.");
        return builder.toString();
    }
}
