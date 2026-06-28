package com.vibecoding.astraplanner.ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JWindow;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.geom.Path2D;

/**
 * Shared base frame for all application windows.
 */
public abstract class AppFrame extends JFrame {
    protected AppFrame(String title) {
        super(title);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setSize(980, 700);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Theme.BACKGROUND);
    }

    public static void playTransition(JFrame fromFrame, JFrame toFrame) {
        if (fromFrame != null) {
            if ((fromFrame.getExtendedState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH) {
                toFrame.setExtendedState(JFrame.NORMAL);
                toFrame.setBounds(fromFrame.getBounds());
            } else {
                toFrame.setSize(fromFrame.getSize());
                toFrame.setLocation(fromFrame.getLocation());
            }
            toFrame.setLocation(fromFrame.getLocation());
        } else {
            toFrame.setLocationRelativeTo(null);
        }

        JWindow overlay = new JWindow();
        overlay.setBackground(new Color(0, 0, 0, 0));
        TransitionPanel panel = new TransitionPanel();
        panel.setPreferredSize(new Dimension(450, 130));
        overlay.add(panel);
        overlay.pack();
        int baseX;
        int baseY;
        if (fromFrame != null) {
            baseX = fromFrame.getX() + fromFrame.getWidth() / 2 - overlay.getWidth() / 2;
            baseY = fromFrame.getY() + fromFrame.getHeight() / 2 - overlay.getHeight() / 2;
        } else {
            baseX = toFrame.getX() + toFrame.getWidth() / 2 - overlay.getWidth() / 2;
            baseY = toFrame.getY() + toFrame.getHeight() / 2 - overlay.getHeight() / 2;
        }
        overlay.setLocation(baseX, baseY + 16);
        overlay.setVisible(true);
        safelySetOpacity(overlay, 0.12f);

        final int frames = 16;
        final int[] step = {0};
        final boolean[] targetShown = {false};
        Timer timer = new Timer(18, null);
        timer.addActionListener((ActionEvent event) -> {
            step[0]++;
            float progress = Math.min(1f, step[0] / (float) frames);
            panel.setProgress(progress);
            safelySetOpacity(overlay, 0.18f + (0.8f * progress));
            overlay.setLocation(baseX, baseY + Math.round((1f - progress) * 16f));
            if (!targetShown[0] && progress >= 0.58f) {
                toFrame.setVisible(true);
                targetShown[0] = true;
            }
            if (progress >= 1f) {
                timer.stop();
                overlay.dispose();
                if (fromFrame != null) {
                    fromFrame.dispose();
                }
            }
        });
        timer.start();
    }

    private static void safelySetOpacity(JWindow window, float opacity) {
        try {
            window.setOpacity(Math.max(0f, Math.min(1f, opacity)));
        } catch (UnsupportedOperationException ignored) {
        }
    }

    private static final class TransitionPanel extends JPanel {
        private float progress;

        private TransitionPanel() {
            setOpaque(false);
        }

        private void setProgress(float progress) {
            this.progress = progress;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Path2D shell = new Path2D.Double();
            shell.moveTo(18, 0);
            shell.lineTo(getWidth() - 52, 0);
            shell.lineTo(getWidth() - 1, 24);
            shell.lineTo(getWidth() - 1, getHeight() - 18);
            shell.lineTo(getWidth() - 20, getHeight() - 1);
            shell.lineTo(30, getHeight() - 1);
            shell.lineTo(0, getHeight() - 22);
            shell.lineTo(0, 18);
            shell.closePath();

            g2.setPaint(new java.awt.GradientPaint(0, 0, new Color(12, 14, 58, 240), getWidth(), getHeight(),
                    new Color(86, 13, 144, 245)));
            g2.fill(shell);
            g2.setColor(new Color(255, 255, 255, 20));
            g2.fillRect(0, 0, getWidth(), getHeight() / 2);
            g2.setColor(new Color(106, 235, 255, 36));
            g2.fillRoundRect(24, 24, Math.max(40, Math.round((getWidth() - 48) * progress)), 10, 10, 10);
            for (int y = 18; y < getHeight() - 14; y += 7) {
                g2.setColor(new Color(255, 255, 255, 10));
                g2.drawLine(16, y, getWidth() - 16, y);
            }
            g2.setColor(new Color(106, 235, 255, 52));
            g2.setStroke(new java.awt.BasicStroke(6f));
            g2.draw(shell);
            g2.setPaint(new java.awt.GradientPaint(0, 0, Theme.ACCENT_BLUE, getWidth(), getHeight(), Theme.ACCENT));
            g2.setStroke(new java.awt.BasicStroke(1.8f));
            g2.draw(shell);
            g2.setColor(Theme.TEXT_PRIMARY);
            g2.setFont(Theme.DISPLAY_FONT.deriveFont(Font.PLAIN, 22f));
            g2.drawString("SWITCHING VIEW", 26, 54);
            g2.setFont(Theme.SUBTITLE_FONT);
            g2.setColor(Theme.TEXT_SECONDARY);
            g2.drawString("Buffered neon transition in progress...", 26, 78);
            g2.setColor(Theme.TEXT_HIGHLIGHT);
            g2.drawString((int) Math.round(progress * 100) + "%", getWidth() - 70, getHeight() - 22);
            g2.dispose();
        }
    }
}
