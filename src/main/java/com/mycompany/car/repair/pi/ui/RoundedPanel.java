package com.mycompany.car.repair.pi.ui;

import javax.swing.*;
import java.awt.*;

public class RoundedPanel extends JPanel {
    private int radius = 24;
    private Color backgroundColor = Theme.CARD;
    private boolean shadow = true;

    public RoundedPanel() {
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
    }

    public RoundedPanel(int radius) {
        this();
        this.radius = radius;
    }

    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        repaint();
    }

    public void setShadow(boolean shadow) {
        this.shadow = shadow;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        if (shadow) {
            g2.setColor(new Color(17, 24, 39, 18));
            g2.fillRoundRect(6, 8, w - 12, h - 12, radius, radius);
        }
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, w - 8, h - 10, radius, radius);
        g2.setColor(Theme.BORDER);
        g2.drawRoundRect(0, 0, w - 8, h - 10, radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
