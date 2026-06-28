package com.vibecoding.astraplanner.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;

/**
 * Shared styling helpers for a polished multi-window UI.
 */
public final class Theme {
    public static Color BACKGROUND = new Color(50, 52, 84);
    public static Color SURFACE = new Color(72, 72, 112);
    public static Color SURFACE_ALT = new Color(96, 96, 138);
    public static Color PANEL_GLOW = new Color(103, 227, 255);
    public static Color ACCENT = new Color(255, 79, 214);
    public static Color ACCENT_BLUE = new Color(106, 235, 255);
    public static Color ACCENT_VIOLET = new Color(141, 92, 255);
    public static Color ACCENT_AMBER = new Color(255, 176, 60);
    public static Color TEXT_PRIMARY = new Color(246, 238, 255);
    public static Color TEXT_SECONDARY = new Color(117, 236, 255);
    public static Color TEXT_HIGHLIGHT = new Color(255, 182, 73);
    public static Color TEXT_MUTED = new Color(205, 195, 232);
    public static Color DANGER = new Color(255, 124, 124);
    public static final Font TITLE_FONT = new Font("Segoe UI Semibold", Font.PLAIN, 28);
    public static final Font SUBTITLE_FONT = new Font("Segoe UI Semibold", Font.PLAIN, 14);
    public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font DISPLAY_FONT = new Font("Segoe UI Black", Font.PLAIN, 30);

    private Theme() {
    }

    public static void setMood(String mood) {
        String selectedMood = mood == null ? "Aurora" : mood;
        switch (selectedMood) {
            case "Nebula":
                BACKGROUND = new Color(56, 48, 96);
                SURFACE = new Color(81, 69, 126);
                SURFACE_ALT = new Color(104, 89, 152);
                PANEL_GLOW = new Color(126, 204, 255);
                ACCENT = new Color(255, 103, 224);
                ACCENT_BLUE = new Color(123, 240, 255);
                ACCENT_VIOLET = new Color(167, 110, 255);
                ACCENT_AMBER = new Color(255, 190, 88);
                TEXT_PRIMARY = new Color(250, 244, 255);
                TEXT_SECONDARY = new Color(148, 237, 255);
                TEXT_HIGHLIGHT = new Color(255, 196, 96);
                TEXT_MUTED = new Color(214, 205, 236);
                break;
            case "Minimal":
                BACKGROUND = new Color(86, 92, 126);
                SURFACE = new Color(112, 118, 156);
                SURFACE_ALT = new Color(134, 141, 180);
                PANEL_GLOW = new Color(119, 210, 255);
                ACCENT = new Color(160, 119, 255);
                ACCENT_BLUE = new Color(132, 224, 255);
                ACCENT_VIOLET = new Color(151, 133, 255);
                ACCENT_AMBER = new Color(255, 199, 106);
                TEXT_PRIMARY = new Color(250, 250, 255);
                TEXT_SECONDARY = new Color(192, 236, 255);
                TEXT_HIGHLIGHT = new Color(255, 210, 120);
                TEXT_MUTED = new Color(228, 229, 242);
                break;
            case "Momentum":
                BACKGROUND = new Color(67, 59, 80);
                SURFACE = new Color(93, 80, 107);
                SURFACE_ALT = new Color(118, 100, 133);
                PANEL_GLOW = new Color(103, 227, 255);
                ACCENT = new Color(255, 117, 170);
                ACCENT_BLUE = new Color(105, 226, 246);
                ACCENT_VIOLET = new Color(170, 122, 255);
                ACCENT_AMBER = new Color(255, 188, 72);
                TEXT_PRIMARY = new Color(249, 244, 250);
                TEXT_SECONDARY = new Color(150, 232, 255);
                TEXT_HIGHLIGHT = new Color(255, 202, 92);
                TEXT_MUTED = new Color(219, 205, 220);
                break;
            case "Aurora":
            default:
                BACKGROUND = new Color(50, 52, 84);
                SURFACE = new Color(72, 72, 112);
                SURFACE_ALT = new Color(96, 96, 138);
                PANEL_GLOW = new Color(103, 227, 255);
                ACCENT = new Color(255, 79, 214);
                ACCENT_BLUE = new Color(106, 235, 255);
                ACCENT_VIOLET = new Color(141, 92, 255);
                ACCENT_AMBER = new Color(255, 176, 60);
                TEXT_PRIMARY = new Color(246, 238, 255);
                TEXT_SECONDARY = new Color(117, 236, 255);
                TEXT_HIGHLIGHT = new Color(255, 182, 73);
                TEXT_MUTED = new Color(205, 195, 232);
                break;
        }
    }

    public static void applyGlobalDefaults() {
        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("Label.foreground", TEXT_PRIMARY);
        UIManager.put("Label.font", BODY_FONT);
        UIManager.put("Button.font", BODY_FONT);
        UIManager.put("TextField.font", BODY_FONT);
        UIManager.put("ComboBox.font", BODY_FONT);
        UIManager.put("Table.font", BODY_FONT);
        UIManager.put("TableHeader.font", BODY_FONT.deriveFont(Font.BOLD));
        UIManager.put("TextField.background", SURFACE_ALT);
        UIManager.put("TextField.foreground", TEXT_PRIMARY);
        UIManager.put("TextField.caretForeground", TEXT_PRIMARY);
        UIManager.put("ComboBox.background", SURFACE_ALT);
        UIManager.put("ComboBox.foreground", TEXT_PRIMARY);
        UIManager.put("ComboBox.selectionBackground", SURFACE);
        UIManager.put("ComboBox.selectionForeground", TEXT_PRIMARY);
        UIManager.put("Table.background", SURFACE);
        UIManager.put("Table.foreground", TEXT_PRIMARY);
        UIManager.put("Table.selectionBackground", new Color(255, 79, 214, 120));
        UIManager.put("Table.selectionForeground", TEXT_PRIMARY);
        UIManager.put("Table.gridColor", new Color(106, 235, 255, 60));
        UIManager.put("TableHeader.background", SURFACE_ALT);
        UIManager.put("TableHeader.foreground", TEXT_SECONDARY);
    }

    public static JPanel createCard() {
        JPanel panel = new TechCardPanel();
        panel.setOpaque(false);
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                new NeonBorder(),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        return panel;
    }

    public static JButton createPrimaryButton(String text) {
        JButton button = new NeonButton(text, true);
        configureButton(button, true);
        return button;
    }

    public static JButton createSecondaryButton(String text) {
        JButton button = new NeonButton(text, false);
        configureButton(button, false);
        return button;
    }

    private static void configureButton(JButton button, boolean primary) {
        button.setBackground(primary ? new Color(52, 14, 104) : new Color(17, 18, 54));
        button.setForeground(primary ? TEXT_PRIMARY : TEXT_SECONDARY);
        button.setFont(BODY_FONT.deriveFont(Font.BOLD, 14f));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        button.setMargin(new Insets(10, 18, 10, 18));
    }

    public static JTextArea styleTextArea(JTextArea area) {
        area.setBackground(SURFACE_ALT);
        area.setForeground(TEXT_PRIMARY);
        area.setCaretColor(TEXT_PRIMARY);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(BODY_FONT);
        area.setBorder(BorderFactory.createCompoundBorder(new NeonBorder(new Color(106, 235, 255, 180)), BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        return area;
    }

    public static void styleInput(JComponent component) {
        component.setForeground(TEXT_PRIMARY);
        component.setBackground(SURFACE_ALT);
        component.setFont(BODY_FONT);
        component.setBorder(BorderFactory.createCompoundBorder(new NeonBorder(new Color(106, 235, 255, 150)), BorderFactory.createEmptyBorder(8, 10, 8, 10)));
    }

    public static void styleScrollPane(JScrollPane scrollPane) {
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(new NeonBorder(new Color(255, 79, 214, 150)));
    }

    public static void styleTable(JTable table) {
        table.setOpaque(true);
        table.setBackground(SURFACE);
        table.setForeground(TEXT_PRIMARY);
        table.setGridColor(new Color(106, 235, 255, 70));
        table.setSelectionBackground(new Color(255, 79, 214, 110));
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setRowHeight(28);
    }

    public static void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setBackground(SURFACE_ALT);
        comboBox.setForeground(TEXT_PRIMARY);
        comboBox.setBorder(new NeonBorder(new Color(106, 235, 255, 150)));
        comboBox.setOpaque(true);
        comboBox.setFocusable(false);
        comboBox.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                BasicArrowButton button = new BasicArrowButton(BasicArrowButton.SOUTH, SURFACE, SURFACE_ALT, TEXT_PRIMARY, SURFACE);
                button.setBorder(BorderFactory.createEmptyBorder());
                return button;
            }

            @Override
            public void paintCurrentValueBackground(Graphics graphics, Rectangle bounds, boolean hasFocus) {
                graphics.setColor(SURFACE_ALT);
                graphics.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }
        });
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                Component component = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                component.setBackground(isSelected ? SURFACE : SURFACE_ALT);
                component.setForeground(TEXT_PRIMARY);
                if (component instanceof JComponent) {
                    ((JComponent) component).setOpaque(true);
                    ((JComponent) component).setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
                }
                list.setSelectionBackground(SURFACE);
                list.setSelectionForeground(TEXT_PRIMARY);
                list.setBackground(SURFACE_ALT);
                list.setForeground(TEXT_PRIMARY);
                return component;
            }
        });
    }

    public static JPanel createGradientHero(String title, String subtitle) {
        return new GradientHeroPanel(title, subtitle);
    }

    private static void paintScanlines(Graphics2D g2, int width, int height, int alpha) {
        g2.setColor(new Color(255, 255, 255, alpha));
        for (int y = 10; y < height; y += 7) {
            g2.drawLine(10, y, width - 12, y);
        }
    }

    private static final class TechCardPanel extends JPanel {
        private TechCardPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            ShapeWithCut shape = new ShapeWithCut(0, 0, getWidth() - 1, getHeight() - 1);
            g2.setColor(new Color(106, 235, 255, 26));
            g2.fill(shape.outer);
            g2.setPaint(new GradientPaint(0, 0, new Color(13, 14, 49, 230), getWidth(), getHeight(),
                    new Color(58, 16, 98, 235)));
            g2.fill(shape.inner);
            g2.setColor(new Color(255, 255, 255, 5));
            g2.fillRect(0, 0, getWidth(), getHeight() / 3);
            paintScanlines(g2, getWidth(), getHeight(), 6);
            g2.setStroke(new BasicStroke(1.4f));
            g2.setColor(new Color(106, 235, 255, 110));
            g2.drawLine(18, 16, Math.min(118, getWidth() - 24), 16);
            g2.drawLine(16, 18, 16, Math.min(48, getHeight() - 20));
            g2.setColor(new Color(255, 79, 214, 110));
            g2.drawLine(getWidth() - 120, getHeight() - 18, getWidth() - 20, getHeight() - 18);
            g2.drawLine(getWidth() - 18, getHeight() - 46, getWidth() - 18, getHeight() - 18);
            g2.dispose();
            super.paintComponent(graphics);
        }
    }

    private static final class GradientHeroPanel extends JPanel {
        private final String title;
        private final String subtitle;

        private GradientHeroPanel(String title, String subtitle) {
            this.title = title;
            this.subtitle = subtitle;
            setOpaque(false);
            setPreferredSize(new Dimension(860, 150));
            setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            ShapeWithCut shape = new ShapeWithCut(0, 0, getWidth() - 1, getHeight() - 1);
            g2.setPaint(new GradientPaint(0, 0, new Color(12, 14, 56), getWidth(), getHeight(), new Color(83, 14, 146)));
            g2.fill(shape.outer);
            g2.setColor(new Color(255, 255, 255, 8));
            g2.fillRect(0, 0, getWidth(), getHeight() / 2);
            paintScanlines(g2, getWidth(), getHeight(), 7);
            g2.setColor(new Color(106, 235, 255, 40));
            g2.setStroke(new BasicStroke(6f));
            g2.draw(shape.outer);
            g2.setPaint(new GradientPaint(0, 0, new Color(106, 235, 255, 230), getWidth(), getHeight(),
                    new Color(255, 79, 214, 230)));
            g2.setStroke(new BasicStroke(1.8f));
            g2.draw(shape.outer);
            g2.setColor(new Color(255, 255, 255, 45));
            g2.draw(shape.inner);
            g2.setColor(new Color(106, 235, 255, 110));
            Path2D path = new Path2D.Double();
            path.moveTo(18, 18);
            path.lineTo(138, 18);
            path.lineTo(160, 30);
            path.lineTo(getWidth() - 68, 30);
            path.lineTo(getWidth() - 24, 18);
            g2.draw(path);
            g2.setFont(DISPLAY_FONT);
            g2.setColor(new Color(106, 235, 255, 180));
            g2.drawString(title, 27, 63);
            g2.setColor(new Color(255, 79, 214, 180));
            g2.drawString(title, 21, 57);
            g2.setColor(TEXT_PRIMARY);
            g2.drawString(title, 24, 60);
            g2.setFont(SUBTITLE_FONT);
            g2.setColor(TEXT_SECONDARY);
            g2.drawString(subtitle, 24, 94);
            g2.setColor(TEXT_HIGHLIGHT);
            g2.drawString("1999 SYS READY", getWidth() - 138, getHeight() - 24);
            g2.dispose();
        }
    }

    private static final class NeonBorder extends AbstractBorder {
        private final Color glow;

        private NeonBorder() {
            this(new Color(106, 235, 255, 200));
        }

        private NeonBorder(Color glow) {
            this.glow = glow;
        }

        @Override
        public Insets getBorderInsets(Component component) {
            return new Insets(2, 2, 2, 2);
        }

        @Override
        public Insets getBorderInsets(Component component, Insets insets) {
            insets.set(2, 2, 2, 2);
            return insets;
        }

        @Override
        public void paintBorder(Component component, Graphics graphics, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            ShapeWithCut shape = new ShapeWithCut(x + 1, y + 1, width - 3, height - 3);
            g2.setColor(new Color(glow.getRed(), glow.getGreen(), glow.getBlue(), 50));
            g2.setStroke(new BasicStroke(4f));
            g2.draw(shape.outer);
            g2.setPaint(new GradientPaint(x, y, glow, x + width, y + height, ACCENT));
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(shape.outer);
            g2.setColor(new Color(255, 255, 255, 45));
            g2.draw(shape.inner);
            g2.setStroke(new BasicStroke(1.1f));
            g2.setColor(new Color(255, 255, 255, 70));
            g2.drawLine(x + 16, y + 10, x + 70, y + 10);
            g2.setColor(new Color(ACCENT_AMBER.getRed(), ACCENT_AMBER.getGreen(), ACCENT_AMBER.getBlue(), 120));
            g2.drawLine(x + width - 76, y + height - 10, x + width - 18, y + height - 10);
            g2.dispose();
        }
    }

    private static final class ShapeWithCut {
        private final Path2D outer;
        private final Path2D inner;

        private ShapeWithCut(int x, int y, int width, int height) {
            outer = new Path2D.Double();
            outer.moveTo(x + 12, y);
            outer.lineTo(x + width - 32, y);
            outer.lineTo(x + width, y + 18);
            outer.lineTo(x + width, y + height - 12);
            outer.lineTo(x + width - 14, y + height);
            outer.lineTo(x + 20, y + height);
            outer.lineTo(x, y + height - 18);
            outer.lineTo(x, y + 14);
            outer.closePath();
            inner = new Path2D.Double();
            inner.moveTo(x + 18, y + 8);
            inner.lineTo(x + width - 40, y + 8);
            inner.lineTo(x + width - 10, y + 24);
            inner.lineTo(x + width - 10, y + height - 16);
            inner.lineTo(x + width - 22, y + height - 8);
            inner.lineTo(x + 28, y + height - 8);
            inner.lineTo(x + 8, y + height - 24);
            inner.lineTo(x + 8, y + 22);
            inner.closePath();
        }
    }

    private static final class NeonButton extends JButton {
        private final boolean primary;

        private NeonButton(String text, boolean primary) {
            super(text);
            this.primary = primary;
            setFocusPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color start = primary ? new Color(74, 17, 128, 220) : new Color(15, 28, 70, 205);
            Color end = primary ? new Color(32, 18, 82, 220) : new Color(31, 14, 62, 215);
            Color border = primary ? ACCENT : ACCENT_BLUE;
            ShapeWithCut shape = new ShapeWithCut(1, 1, getWidth() - 3, getHeight() - 3);
            g2.setColor(new Color(border.getRed(), border.getGreen(), border.getBlue(), 52));
            g2.fill(shape.outer);
            g2.setPaint(new GradientPaint(0, 0, start, getWidth(), getHeight(), end));
            g2.fill(shape.inner);
            if (getModel().isRollover()) {
                g2.setColor(new Color(255, 255, 255, 22));
                g2.fill(shape.inner);
            }
            if (getModel().isPressed()) {
                g2.setColor(new Color(0, 0, 0, 30));
                g2.fill(shape.inner);
            }
            g2.setColor(new Color(border.getRed(), border.getGreen(), border.getBlue(), 80));
            g2.setStroke(new BasicStroke(4f));
            g2.draw(shape.outer);
            g2.setPaint(new GradientPaint(0, 0, border, getWidth(), getHeight(), primary ? ACCENT_BLUE : ACCENT));
            g2.setStroke(new BasicStroke(1.25f));
            g2.draw(shape.outer);
            g2.dispose();
            super.paintComponent(graphics);
        }
    }
}
