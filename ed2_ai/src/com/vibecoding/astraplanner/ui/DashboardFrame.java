package com.vibecoding.astraplanner.ui;

import com.vibecoding.astraplanner.controller.ApplicationController;
import com.vibecoding.astraplanner.model.PlannerData;
import com.vibecoding.astraplanner.model.TaskItem;
import com.vibecoding.astraplanner.model.TaskStatus;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/**
 * Primary overview window.
 */
public class DashboardFrame extends AppFrame {
    public DashboardFrame(ApplicationController controller) {
        super("Astra Planner - Dashboard");
        PlannerData data = controller.getPlannerData();

        add(NavigationPanel.create(controller, "Dashboard"), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        content.add(Theme.createGradientHero(
                "Welcome back, " + data.getProfileName(),
                "A polished multi-window Java Swing planner with local persistence and reflective workflow."),
                BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2, 2, 18, 18));
        center.setBackground(Theme.BACKGROUND);
        center.add(buildMetricCard("Open Tasks", String.valueOf(data.getTasks().stream().filter(task -> task.getStatus() != TaskStatus.COMPLETED).count()), "Tasks still demanding attention"));
        center.add(buildMetricCard("Completed", String.valueOf(data.getTasks().stream().filter(task -> task.getStatus() == TaskStatus.COMPLETED).count()), "Items closed this planning cycle"));
        center.add(buildMetricCard("Focus Session Logs", String.valueOf(data.getSessions().size()), "Saved focus timer records used for duration and energy analytics"));
        center.add(buildMetricCard("Journal Records", String.valueOf(data.getJournalEntries().size()), "Saved reflection notes covering highlights, challenges, and next actions"));

        JPanel right = Theme.createCard();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Upcoming Priorities");
        title.setFont(Theme.TITLE_FONT.deriveFont(20f));
        right.add(title);
        right.add(Box.createVerticalStrut(12));
        long activeTaskCount = data.getTasks().stream().filter(task -> task.getStatus() != TaskStatus.COMPLETED).count();
        if (activeTaskCount == 0) {
            JLabel emptyLabel = new JLabel("<html><body style='width:260px'>No active priorities are waiting right now. Completed tasks remain saved for analytics and file history.</body></html>");
            emptyLabel.setForeground(Theme.TEXT_MUTED);
            right.add(emptyLabel);
        } else {
            for (TaskItem task : data.getTasks()) {
                if (task.getStatus() == TaskStatus.COMPLETED) {
                    continue;
                }
                right.add(buildTaskSummary(task));
                right.add(Box.createVerticalStrut(10));
            }
        }

        JPanel body = new JPanel(new GridLayout(1, 2, 18, 18));
        body.setBackground(Theme.BACKGROUND);
        body.add(center);
        JScrollPane rightScroll = new JScrollPane(right);
        Theme.styleScrollPane(rightScroll);
        body.add(rightScroll);

        content.add(body, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);
    }

    private JPanel buildMetricCard(String heading, String value, String note) {
        JPanel panel = Theme.createCard();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel headingLabel = new JLabel(heading);
        headingLabel.setForeground(Theme.TEXT_SECONDARY);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(Theme.TITLE_FONT.deriveFont(34f));
        valueLabel.setForeground(Theme.TEXT_HIGHLIGHT);
        JLabel noteLabel = new JLabel("<html><body style='width:220px'>" + note + "</body></html>");
        noteLabel.setForeground(Theme.TEXT_MUTED);
        panel.add(headingLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(valueLabel);
        panel.add(Box.createVerticalStrut(8));
        panel.add(noteLabel);
        return panel;
    }

    private JPanel buildTaskSummary(TaskItem task) {
        JPanel panel = Theme.createCard();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Theme.SURFACE_ALT);
        JLabel title = new JLabel(task.getTitle());
        title.setFont(Theme.BODY_FONT.deriveFont(17f));
        title.setForeground(Theme.TEXT_HIGHLIGHT);
        JLabel meta = new JLabel(task.getCategory() + " • " + task.getPriority() + " • Due " + task.getDueDate());
        meta.setForeground(Theme.TEXT_SECONDARY);
        JLabel notes = new JLabel("<html><body style='width:260px'>" + task.getNotes() + "</body></html>");
        notes.setForeground(Theme.TEXT_MUTED);
        panel.add(title);
        panel.add(Box.createVerticalStrut(6));
        panel.add(meta);
        panel.add(Box.createVerticalStrut(6));
        panel.add(notes);
        return panel;
    }
}
