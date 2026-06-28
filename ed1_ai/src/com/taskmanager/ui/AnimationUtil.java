package com.taskmanager.ui;

import javax.swing.*;
import java.awt.*;

/**
 * AnimationUtil - Provides window transition animations for cyberpunk aesthetic.
 * Note: Opacity animations require undecorated windows; simplified for decorated frames.
 */
public class AnimationUtil {
    
    private static final int SLIDE_DURATION = 200;
    private static final int FPS = 30;
    private static final int FRAME_DELAY = 1000 / FPS;
    
    /**
     * Slide in animation from the right.
     * @param window The window to animate
     */
    public static void slideIn(Window window) {
        Point originalLocation = window.getLocation();
        int startX = originalLocation.x + 40;
        int targetX = originalLocation.x;
        
        window.setLocation(startX, originalLocation.y);
        
        SwingWorker<Void, Point> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                int steps = SLIDE_DURATION / FRAME_DELAY;
                
                for (int i = 1; i <= steps; i++) {
                    float progress = (float) i / steps;
                    float eased = 1 - (1 - progress) * (1 - progress);
                    
                    int currentX = (int) (startX + (targetX - startX) * eased);
                    publish(new Point(currentX, originalLocation.y));
                    Thread.sleep(FRAME_DELAY);
                }
                return null;
            }
            
            @Override
            protected void process(java.util.List<Point> chunks) {
                Point point = chunks.get(chunks.size() - 1);
                window.setLocation(point);
            }
        };
        worker.execute();
    }
    
    /**
     * Cyberpunk slide-in effect with position offset.
     * @param window The window to animate
     */
    public static void cyberpunkAppear(Window window) {
        Point original = window.getLocation();
        
        SwingWorker<Void, Object> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                // Quick slide from right
                int startX = original.x + 30;
                window.setLocation(startX, original.y);
                
                int steps = 10;
                for (int i = 1; i <= steps; i++) {
                    float progress = (float) i / steps;
                    float eased = 1 - (1 - progress) * (1 - progress);
                    int currentX = (int) (startX + (original.x - startX) * eased);
                    window.setLocation(currentX, original.y);
                    Thread.sleep(25);
                }
                
                // Settle at final position
                window.setLocation(original);
                return null;
            }
        };
        worker.execute();
    }
    
    /**
     * Simple fade in - just shows the window (for decorated windows).
     * @param window The window to show
     */
    public static void fadeIn(Window window) {
        window.setVisible(true);
    }
    
    /**
     * Pulse glow effect on a component.
     * @param component The component to pulse
     */
    public static void pulseGlow(JComponent component) {
        Timer timer = new Timer(50, null);
        final int[] counter = {0};
        final Color originalBg = component.getBackground();
        
        timer.addActionListener(e -> {
            counter[0]++;
            float phase = (float) Math.sin(counter[0] * 0.3) * 0.5f + 0.5f;
            
            int r = (int)(ThemeManager.NEON_CYAN.getRed() * phase + originalBg.getRed() * (1 - phase));
            int g = (int)(ThemeManager.NEON_CYAN.getGreen() * phase + originalBg.getGreen() * (1 - phase));
            int b = (int)(ThemeManager.NEON_CYAN.getBlue() * phase + originalBg.getBlue() * (1 - phase));
            
            component.setBackground(new Color(r, g, b));
            component.repaint();
            
            if (counter[0] >= 40) {
                timer.stop();
                component.setBackground(originalBg);
                component.repaint();
            }
        });
        
        timer.start();
    }
}