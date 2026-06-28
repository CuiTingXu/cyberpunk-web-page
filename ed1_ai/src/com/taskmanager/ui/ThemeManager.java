package com.taskmanager.ui;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * ThemeManager provides Cyberpunk/Sci-Fi styling for the application.
 * Features neon colors, dark backgrounds, and glowing effects.
 */
public class ThemeManager {
    // Cyberpunk Color Palette
    public static final Color NEON_CYAN = new Color(0, 255, 255);           // Cyan neon
    public static final Color NEON_PURPLE = new Color(180, 0, 255);         // Purple neon
    public static final Color NEON_PINK = new Color(255, 0, 128);           // Pink neon
    public static final Color NEON_BLUE = new Color(0, 128, 255);           // Blue neon
    public static final Color NEON_GREEN = new Color(0, 255, 128);          // Green neon
    public static final Color NEON_YELLOW = new Color(255, 255, 0);         // Yellow neon
    public static final Color NEON_ORANGE = new Color(255, 165, 0);         // Orange LED
    public static final Color NEON_RED = new Color(255, 50, 50);            // Red neon
    
    // Background Colors
    public static final Color BG_DARK = new Color(10, 5, 20);               // Very dark purple
    public static final Color BG_MEDIUM = new Color(20, 10, 40);            // Dark purple
    public static final Color BG_PANEL = new Color(30, 15, 60);             // Panel background
    public static final Color BG_CARD = new Color(40, 20, 80);              // Card background
    
    // Primary Theme Colors
    public static final Color PRIMARY_COLOR = NEON_PURPLE;
    public static final Color SECONDARY_COLOR = NEON_CYAN;
    public static final Color ACCENT_COLOR = NEON_PINK;
    
    // Status Colors
    public static final Color SUCCESS_COLOR = NEON_GREEN;
    public static final Color WARNING_COLOR = NEON_YELLOW;
    public static final Color DANGER_COLOR = NEON_RED;
    
    // Border Colors
    public static final Color BORDER_NEON = NEON_CYAN;
    public static final Color BORDER_PURPLE = NEON_PURPLE;
    
    // Priority Colors
    public static final Color HIGH_PRIORITY = NEON_RED;
    public static final Color MEDIUM_PRIORITY = NEON_YELLOW;
    public static final Color LOW_PRIORITY = NEON_GREEN;
    
    // Text Colors - LED Orange Theme
    public static final Color TEXT_PRIMARY = new Color(255, 200, 100);       // Warm orange
    public static final Color TEXT_SECONDARY = new Color(180, 140, 80);     // Muted orange
    public static final Color TEXT_GLOW = new Color(255, 165, 0);          // Orange glow
    public static final Color TEXT_CYAN = new Color(0, 255, 255);          // Cyan accent
    
    // Fonts - LED/Digital style
    public static final Font TITLE_FONT = new Font("Consolas", Font.BOLD, 28);
    public static final Font SUBTITLE_FONT = new Font("Consolas", Font.BOLD, 18);
    public static final Font BODY_FONT = new Font("Consolas", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Consolas", Font.PLAIN, 12);
    public static final Font BUTTON_FONT = new Font("Consolas", Font.BOLD, 13);
    public static final Font LED_FONT = new Font("Consolas", Font.BOLD, 32);
    public static final Font MONO_FONT = new Font("Consolas", Font.PLAIN, 12);
    
    /**
     * Create a neon-styled button with glow effect.
     * @param text Button text
     * @return Styled JButton
     */
    public static JButton createPrimaryButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(BG_DARK);
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(60, 30, 120));
                } else {
                    g2.setColor(BG_PANEL);
                }
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 8, 8));
                
                // Neon border
                g2.setColor(isEnabled() ? NEON_CYAN : TEXT_SECONDARY);
                g2.setStroke(new BasicStroke(2));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth()-3, getHeight()-3, 8, 8));
                
                // Glow effect
                if (getModel().isRollover()) {
                    g2.setColor(new Color(0, 255, 255, 50));
                    g2.setStroke(new BasicStroke(4));
                    g2.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 8, 8));
                }
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(BUTTON_FONT);
        button.setForeground(NEON_CYAN);
        button.setBackground(BG_PANEL);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
        return button;
    }
    
    /**
     * Create a neon-styled danger button with pink/magenta theme.
     * @param text Button text
     * @return Styled JButton
     */
    public static JButton createDangerButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(BG_DARK);
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(80, 20, 50));
                } else {
                    g2.setColor(BG_PANEL);
                }
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 8, 8));
                
                // Neon border
                g2.setColor(isEnabled() ? NEON_PINK : TEXT_SECONDARY);
                g2.setStroke(new BasicStroke(2));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth()-3, getHeight()-3, 8, 8));
                
                // Glow effect
                if (getModel().isRollover()) {
                    g2.setColor(new Color(255, 0, 128, 50));
                    g2.setStroke(new BasicStroke(4));
                    g2.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 8, 8));
                }
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(BUTTON_FONT);
        button.setForeground(NEON_PINK);
        button.setBackground(BG_PANEL);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
        return button;
    }
    
    /**
     * Create a neon-styled success button with green theme.
     * @param text Button text
     * @return Styled JButton
     */
    public static JButton createSuccessButton(String text) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(BG_DARK);
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(20, 60, 40));
                } else {
                    g2.setColor(BG_PANEL);
                }
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 8, 8));
                
                // Neon border
                g2.setColor(isEnabled() ? NEON_GREEN : TEXT_SECONDARY);
                g2.setStroke(new BasicStroke(2));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth()-3, getHeight()-3, 8, 8));
                
                // Glow effect
                if (getModel().isRollover()) {
                    g2.setColor(new Color(0, 255, 128, 50));
                    g2.setStroke(new BasicStroke(4));
                    g2.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 8, 8));
                }
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setFont(BUTTON_FONT);
        button.setForeground(NEON_GREEN);
        button.setBackground(BG_PANEL);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 40));
        return button;
    }
    
    /**
     * Create a cyberpunk-styled text field with neon border.
     * @param columns Number of columns
     * @return Styled JTextField
     */
    public static JTextField createTextField(int columns) {
        JTextField field = new JTextField(columns) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color borderColor = isFocusOwner() ? NEON_CYAN : BORDER_PURPLE;
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 6, 6));
                
                // Subtle glow when focused
                if (isFocusOwner()) {
                    g2.setColor(new Color(0, 255, 255, 30));
                    g2.setStroke(new BasicStroke(3));
                    g2.draw(new RoundRectangle2D.Float(-1, -1, getWidth()+1, getHeight()+1, 8, 8));
                }
                
                g2.dispose();
            }
        };
        field.setFont(BODY_FONT);
        field.setBackground(BG_DARK);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(NEON_CYAN);
        field.setBorder(new EmptyBorder(8, 10, 8, 10));
        field.setPreferredSize(new Dimension(250, 38));
        return field;
    }
    
    /**
     * Create a cyberpunk-styled text area.
     * @param rows Number of rows
     * @param columns Number of columns
     * @return Styled JTextArea
     */
    public static JTextArea createTextArea(int rows, int columns) {
        JTextArea area = new JTextArea(rows, columns);
        area.setFont(BODY_FONT);
        area.setBackground(BG_DARK);
        area.setForeground(TEXT_PRIMARY);
        area.setCaretColor(NEON_CYAN);
        area.setBorder(new EmptyBorder(8, 10, 8, 10));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }
    
    /**
     * Create a cyberpunk-styled combo box.
     * @param items Items to display
     * @return Styled JComboBox
     */
    @SuppressWarnings("unchecked")
    public static <T> JComboBox<T> createComboBox(T[] items) {
        JComboBox<T> comboBox = new JComboBox<>(items) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(NEON_PURPLE);
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 6, 6));
                g2.dispose();
            }
        };
        comboBox.setFont(BODY_FONT);
        comboBox.setBackground(BG_DARK);
        comboBox.setForeground(TEXT_PRIMARY);
        comboBox.setPreferredSize(new Dimension(250, 38));
        return comboBox;
    }
    
    /**
     * Create a cyberpunk-styled label with optional glow.
     * @param text Label text
     * @param font Font to use
     * @return Styled JLabel
     */
    public static JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Glow effect for titles
                if (font.getSize() >= 18) {
                    g2.setColor(new Color(NEON_CYAN.getRed(), NEON_CYAN.getGreen(), NEON_CYAN.getBlue(), 40));
                    g2.setFont(getFont());
                    g2.drawString(getText(), 2, getHeight() - 5);
                }
                
                g2.dispose();
                super.paintComponent(g);
            }
        };
        label.setFont(font);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }
    
    /**
     * Create a panel with cyberpunk card styling (neon border, dark background).
     * @return Styled JPanel
     */
    public static JPanel createCardPanel() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Dark background
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 10, 10));
                
                // Neon border
                g2.setColor(NEON_PURPLE);
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth()-3, getHeight()-3, 10, 10));
                
                // Inner glow line at top
                g2.setColor(new Color(NEON_CYAN.getRed(), NEON_CYAN.getGreen(), NEON_CYAN.getBlue(), 100));
                g2.setStroke(new BasicStroke(2));
                g2.drawLine(20, 2, getWidth()-20, 2);
                
                g2.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        return panel;
    }
    
    /**
     * Create the main application frame with cyberpunk styling.
     * @param title Window title
     * @return Styled JFrame
     */
    public static JFrame createMainFrame(String title) {
        JFrame frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 650);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(BG_DARK);
        return frame;
    }
    
    /**
     * Get color based on task priority (cyberpunk colors).
     * @param priority Task priority
     * @return Corresponding neon color
     */
    public static Color getPriorityColor(String priority) {
        switch (priority) {
            case "HIGH":
                return HIGH_PRIORITY;
            case "MEDIUM":
                return MEDIUM_PRIORITY;
            case "LOW":
                return LOW_PRIORITY;
            default:
                return TEXT_SECONDARY;
        }
    }
    
    /**
     * Show a styled message dialog.
     * @param parent Parent component
     * @param message Message to display
     * @param title Dialog title
     * @param messageType Message type
     */
    public static void showMessage(Component parent, String message, String title, int messageType) {
        UIManager.put("OptionPane.background", BG_DARK);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
        UIManager.put("Panel.background", BG_DARK);
        UIManager.put("Button.background", BG_PANEL);
        UIManager.put("Button.foreground", NEON_CYAN);
        
        JOptionPane.showMessageDialog(parent, message, title, messageType);
        
        // Reset UI defaults
        UIManager.put("OptionPane.background", null);
        UIManager.put("OptionPane.messageForeground", null);
        UIManager.put("Panel.background", null);
    }
    
    /**
     * Show a styled confirmation dialog.
     * @param parent Parent component
     * @param message Message to display
     * @param title Dialog title
     * @return true if confirmed, false otherwise
     */
    public static boolean showConfirmDialog(Component parent, String message, String title) {
        UIManager.put("OptionPane.background", BG_DARK);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
        UIManager.put("Panel.background", BG_DARK);
        
        int result = JOptionPane.showConfirmDialog(
            parent, message, title, JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE
        );
        
        // Reset UI defaults
        UIManager.put("OptionPane.background", null);
        UIManager.put("OptionPane.messageForeground", null);
        UIManager.put("Panel.background", null);
        
        return result == JOptionPane.YES_OPTION;
    }
}