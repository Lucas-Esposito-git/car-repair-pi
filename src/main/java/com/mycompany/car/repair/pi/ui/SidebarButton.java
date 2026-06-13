package com.mycompany.car.repair.pi.ui;

import javax.swing.*;
import java.awt.*;

public class SidebarButton extends JButton {
    private boolean selected;

    public SidebarButton(String text) {
        super(text);
        setHorizontalAlignment(SwingConstants.LEFT);
        setFont(Theme.BODY_FONT.deriveFont(Font.BOLD));
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        setForeground(Theme.TEXT_MUTED);
    }

    public void setSelectedState(boolean selected) {
        this.selected = selected;
        setForeground(selected ? Theme.LAVENDER_DARK : Theme.TEXT_MUTED);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (selected) {
            g2.setColor(Theme.LAVENDER_LIGHT);
            g2.fillRoundRect(0, 2, getWidth() - 4, getHeight() - 4, 18, 18);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
