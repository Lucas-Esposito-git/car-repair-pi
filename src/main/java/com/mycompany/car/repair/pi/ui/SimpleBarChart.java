package com.mycompany.car.repair.pi.ui;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class SimpleBarChart extends RoundedPanel {
    private Map<String, Long> data = new LinkedHashMap<>();

    public SimpleBarChart() {
        super(26);
        setPreferredSize(new Dimension(500, 260));
    }

    public void setData(Map<String, Long> data) {
        this.data = data;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int x = 35;
        int yBase = getHeight() - 55;
        int chartHeight = Math.max(80, getHeight() - 115);
        long max = data.values().stream().mapToLong(Long::longValue).max().orElse(1);
        int barW = data.isEmpty() ? 40 : Math.max(36, (getWidth() - 90) / data.size() - 16);
        g2.setFont(Theme.SMALL_FONT);
        for (Map.Entry<String, Long> entry : data.entrySet()) {
            int h = (int) ((entry.getValue() * 1.0 / Math.max(1, max)) * chartHeight);
            GradientPaint gp = new GradientPaint(x, yBase - h, Theme.LAVENDER, x, yBase, Theme.LAVENDER_LIGHT);
            g2.setPaint(gp);
            g2.fillRoundRect(x, yBase - h, barW, h, 14, 14);
            g2.setColor(Theme.TEXT);
            g2.drawString(String.valueOf(entry.getValue()), x + 6, yBase - h - 6);
            g2.setColor(Theme.TEXT_MUTED);
            g2.drawString(entry.getKey(), x - 2, yBase + 22);
            x += barW + 16;
        }
        g2.dispose();
    }
}
