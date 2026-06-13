package com.mycompany.car.repair.pi.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;

public class RoundedComboBox<T> extends JComboBox<T> {
    private final int radius = 16;

    public RoundedComboBox() {
        super();
        setOpaque(false);
        setFocusable(false);
        setFont(Theme.BODY_FONT);
        setForeground(Theme.TEXT);
        setBackground(Color.WHITE);
        setBorder(new EmptyBorder(8, 12, 8, 12));
        setPreferredSize(new Dimension(220, 40));
        setMaximumRowCount(8);
        setRenderer(new ModernComboRenderer());
        setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = new JButton("⌄");
                button.setBorder(BorderFactory.createEmptyBorder());
                button.setContentAreaFilled(false);
                button.setFocusPainted(false);
                button.setForeground(Theme.LAVENDER_DARK);
                button.setFont(Theme.BODY_FONT.deriveFont(Font.BOLD, 16f));
                button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                return button;
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.setColor(Theme.BORDER);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }

    private static class ModernComboRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setFont(Theme.BODY_FONT);
            label.setBorder(new EmptyBorder(9, 12, 9, 12));
            if (isSelected) {
                label.setBackground(Theme.LAVENDER_LIGHT);
                label.setForeground(Theme.LAVENDER_DARK);
            } else {
                label.setBackground(Color.WHITE);
                label.setForeground(Theme.TEXT);
            }
            return label;
        }
    }
}
