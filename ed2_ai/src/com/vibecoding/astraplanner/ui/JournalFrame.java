package com.vibecoding.astraplanner.ui;

import com.vibecoding.astraplanner.controller.ApplicationController;
import com.vibecoding.astraplanner.model.JournalEntry;
import com.vibecoding.astraplanner.util.Dialogs;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.time.LocalDate;

/**
 * Reflection journal window.
 */
public class JournalFrame extends AppFrame {
    public JournalFrame(ApplicationController controller) {
        super("Astra Planner - Journal");
        add(NavigationPanel.create(controller, "Journal"), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setBackground(Theme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        content.add(Theme.createGradientHero("Reflection Journal", "Capture wins, blockers and next steps to show thoughtful human-AI workflow."), BorderLayout.NORTH);

        JTable table = new JTable(buildModel(controller));
        configureTable(table);
        JScrollPane tableScroll = new JScrollPane(table);
        Theme.styleScrollPane(tableScroll);

        JPanel form = Theme.createCard();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        JTextField dateField = new JTextField(LocalDate.now().toString());
        Theme.styleInput(dateField);
        JTextArea highlightArea = Theme.styleTextArea(new JTextArea(4, 20));
        JTextArea challengeArea = Theme.styleTextArea(new JTextArea(4, 20));
        JTextArea nextArea = Theme.styleTextArea(new JTextArea(4, 20));
        JScrollPane highlightScroll = new JScrollPane(highlightArea);
        JScrollPane challengeScroll = new JScrollPane(challengeArea);
        JScrollPane nextScroll = new JScrollPane(nextArea);
        Theme.styleScrollPane(highlightScroll);
        Theme.styleScrollPane(challengeScroll);
        Theme.styleScrollPane(nextScroll);

        form.add(field("Date (YYYY-MM-DD)", dateField));
        form.add(field("Highlight", highlightScroll));
        form.add(field("Challenge", challengeScroll));
        form.add(field("Next Action", nextScroll));

        JButton addButton = Theme.createPrimaryButton("Add Reflection");
        JButton saveButton = Theme.createSecondaryButton("Save To File");
        addButton.addActionListener(event -> {
            try {
                if (highlightArea.getText().trim().isEmpty() || challengeArea.getText().trim().isEmpty() || nextArea.getText().trim().isEmpty()) {
                    Dialogs.error(this, "All reflection fields are required.");
                    return;
                }
                controller.addJournalEntry(new JournalEntry(LocalDate.parse(dateField.getText().trim()),
                        highlightArea.getText().trim(), challengeArea.getText().trim(), nextArea.getText().trim()));
                table.setModel(buildModel(controller));
                configureTable(table);
                Dialogs.info(this, "Journal entry added.");
            } catch (Exception exception) {
                Dialogs.error(this, "Unable to add reflection. Please check the date format.");
            }
        });
        saveButton.addActionListener(event -> controller.saveData(this));
        form.add(addButton);
        form.add(Box.createVerticalStrut(10));
        form.add(saveButton);

        JPanel main = new JPanel(new GridLayout(1, 2, 18, 18));
        main.setOpaque(false);
        main.add(tableScroll);
        main.add(form);
        content.add(main, BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);
    }

    private DefaultTableModel buildModel(ApplicationController controller) {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Date", "Highlight", "Challenge", "Next Action"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (JournalEntry entry : controller.getPlannerData().getJournalEntries()) {
            model.addRow(new Object[]{entry.getDate(), entry.getHighlight(), entry.getChallenge(), entry.getNextAction()});
        }
        return model;
    }

    private JPanel field(String labelText, JComponent field) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        JLabel label = new JLabel(labelText);
        label.setForeground(Theme.TEXT_SECONDARY);
        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);
        return panel;
    }

    private void configureTable(JTable table) {
        Theme.styleTable(table);
        table.setDefaultRenderer(Object.class, new MultiLineCellRenderer());
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.getColumnModel().getColumn(0).setPreferredWidth(110);
        table.getColumnModel().getColumn(1).setPreferredWidth(280);
        table.getColumnModel().getColumn(2).setPreferredWidth(320);
        table.getColumnModel().getColumn(3).setPreferredWidth(320);
    }

    private static final class MultiLineCellRenderer extends JTextArea implements TableCellRenderer {
        private final DefaultTableCellRenderer fallback = new DefaultTableCellRenderer();

        private MultiLineCellRenderer() {
            setLineWrap(true);
            setWrapStyleWord(true);
            setOpaque(true);
            setFont(Theme.BODY_FONT);
            setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            if (column == 0) {
                Component component = fallback.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                component.setForeground(Theme.TEXT_PRIMARY);
                component.setBackground(isSelected ? new java.awt.Color(255, 79, 214, 110) : Theme.SURFACE);
                return component;
            }
            setText(value == null ? "" : value.toString());
            setForeground(isSelected ? Theme.TEXT_PRIMARY : Theme.TEXT_PRIMARY);
            setBackground(isSelected ? new java.awt.Color(255, 79, 214, 110) : Theme.SURFACE);
            setSize(table.getColumnModel().getColumn(column).getWidth(), Short.MAX_VALUE);
            int preferredHeight = Math.max(40, getPreferredSize().height);
            if (table.getRowHeight(row) != preferredHeight) {
                table.setRowHeight(row, preferredHeight);
            }
            return this;
        }
    }
}
