package com.mycompany.car.repair.pi.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoundedButton extends JButton {
    private final Color baseColor;
    private final Color hoverColor;
    private Color currentColor;
    private Color textColor;
    private int radius = 18;

    public RoundedButton(String text) {
        this(text, Theme.LAVENDER, Theme.LAVENDER_DARK, Color.WHITE);
    }

    public RoundedButton(String text, Color normalColor, Color hoverColor, Color textColor) {
        super(text);
        this.baseColor = normalColor;
        this.hoverColor = hoverColor;
        this.currentColor = normalColor;
        this.textColor = textColor;
        setFont(Theme.BODY_FONT.deriveFont(Font.BOLD));
        setForeground(textColor);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { currentColor = hoverColor; repaint(); }
            @Override public void mouseExited(MouseEvent e) { currentColor = baseColor; repaint(); }
        });
    }

    public static RoundedButton secondary(String text) {
        return new RoundedButton(text, Theme.LAVENDER_LIGHT, Color.decode("#DDD6FE"), Theme.LAVENDER_DARK);
    }

    public static RoundedButton danger(String text) {
        return new RoundedButton(text, Theme.DANGER, Color.decode("#DC2626"), Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(currentColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
