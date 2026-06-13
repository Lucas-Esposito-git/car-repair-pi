package com.mycompany.car.repair.pi.ui;

import javax.swing.*;
import java.awt.*;

public class StatCard extends RoundedPanel {
    private final JLabel valueLabel;
    private final JLabel descriptionLabel;

    public StatCard(String title, String value, String description) {
        super(26);
        setLayout(new BorderLayout(8, 8));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(Theme.SMALL_FONT.deriveFont(Font.BOLD));
        titleLabel.setForeground(Theme.TEXT_MUTED);
        valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        valueLabel.setForeground(Theme.TEXT);
        descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(Theme.SMALL_FONT);
        descriptionLabel.setForeground(Theme.TEXT_MUTED);
        add(titleLabel, BorderLayout.NORTH);
        add(valueLabel, BorderLayout.CENTER);
        add(descriptionLabel, BorderLayout.SOUTH);
    }

    public void setValue(String value) { valueLabel.setText(value); }
    public void setDescription(String description) { descriptionLabel.setText(description); }
}
