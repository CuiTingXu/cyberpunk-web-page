package com.taskmanager.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * AboutWindow - Information about the application.
 * Displays version, author, and application description.
 */
public class AboutWindow extends JDialog {
    
    public AboutWindow(JFrame parent) {
        super(parent, "// ABOUT", true);
        initializeUI();
    }
    
    /**
     * Initialize the About window UI.
     */
    private void initializeUI() {
        setSize(480, 380);
        setLocationRelativeTo(getParent());
        setResizable(false);
        getContentPane().setBackground(ThemeManager.BG_DARK);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(ThemeManager.BG_DARK);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerPanel.setOpaque(false);
        
        JLabel titleLabel = ThemeManager.createLabel("// TASK MANAGER", ThemeManager.TITLE_FONT);
        titleLabel.setForeground(ThemeManager.NEON_ORANGE);
        headerPanel.add(titleLabel);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Content panel
        JPanel contentPanel = ThemeManager.createCardPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        
        // Application info
        JLabel versionLabel = ThemeManager.createLabel("[SYSTEM] v1.0.0 // CYBERPUNK EDITION", ThemeManager.SUBTITLE_FONT);
        versionLabel.setForeground(ThemeManager.NEON_CYAN);
        versionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(versionLabel);
        contentPanel.add(Box.createVerticalStrut(15));
        
        JLabel descLabel = ThemeManager.createLabel(
            "> Personal productivity system built with Java Swing\n" +
            "> Task management: categories, priorities, due dates\n" +
            "> Auto-save to local file system", 
            ThemeManager.BODY_FONT
        );
        descLabel.setForeground(ThemeManager.TEXT_PRIMARY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        descLabel.setHorizontalAlignment(SwingConstants.LEFT);
        contentPanel.add(descLabel);
        contentPanel.add(Box.createVerticalStrut(20));
        
        // Features list
        JLabel featuresTitle = ThemeManager.createLabel("[FEATURES]", ThemeManager.BUTTON_FONT);
        featuresTitle.setForeground(ThemeManager.NEON_PURPLE);
        featuresTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        contentPanel.add(featuresTitle);
        contentPanel.add(Box.createVerticalStrut(10));
        
        String[] features = {
            "> Create, edit, delete tasks",
            "> Priority levels: LOW / MEDIUM / HIGH",
            "> Categories: PERSONAL / WORK / STUDY",
            "> Filter and sort capabilities",
            "> Automatic data persistence",
            "> Cyberpunk UI with neon effects"
        };
        
        for (String feature : features) {
            JLabel featureLabel = ThemeManager.createLabel(feature, ThemeManager.BODY_FONT);
            featureLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            contentPanel.add(featureLabel);
            contentPanel.add(Box.createVerticalStrut(5));
        }
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Close button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setOpaque(false);
        
        JButton closeButton = ThemeManager.createPrimaryButton("Close");
        closeButton.addActionListener(e -> dispose());
        
        buttonPanel.add(closeButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
}