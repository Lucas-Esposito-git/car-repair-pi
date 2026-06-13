package com.mycompany.car.repair.pi.view;

import com.mycompany.car.repair.pi.ui.*;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainFrame extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final JLabel titleLabel = new JLabel("Dashboard");
    private final Map<String, SidebarButton> buttons = new LinkedHashMap<>();

    public MainFrame() {
        setTitle("Car Repair - AV CAR AUTO CENTER");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 760);
        setMinimumSize(new Dimension(1050, 650));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Theme.BACKGROUND);
        add(createSidebar(), BorderLayout.WEST);
        add(createMainArea(), BorderLayout.CENTER);
        registerView("Dashboard", new DashboardView());
        registerView("Clientes", new ClienteView());
        registerView("Veículos", new VeiculoView());
        registerView("Peças", new PecaView());
        registerView("Serviços", new ServicoInternoView());
        registerView("OS Internas", new OsInternaView());
        showView("Dashboard");
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(Color.WHITE);
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER));

        JLabel logo = new JLabel("  Car Repair");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(Theme.LAVENDER_DARK);
        logo.setBorder(BorderFactory.createEmptyBorder(28, 18, 20, 18));
        sidebar.add(logo, BorderLayout.NORTH);

        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new GridLayout(0, 1, 0, 8));
        menu.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 14));
        for (String name : new String[]{"Dashboard", "Clientes", "Veículos", "Peças", "Serviços", "OS Internas"}) {
            SidebarButton b = new SidebarButton(name);
            b.addActionListener(e -> showView(name));
            buttons.put(name, b);
            menu.add(b);
        }
        sidebar.add(menu, BorderLayout.CENTER);
        JLabel footer = new JLabel("  API: localhost:9081");
        footer.setFont(Theme.SMALL_FONT);
        footer.setForeground(Theme.TEXT_MUTED);
        footer.setBorder(BorderFactory.createEmptyBorder(14, 18, 18, 18));
        sidebar.add(footer, BorderLayout.SOUTH);
        return sidebar;
    }

    private JPanel createMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Theme.BACKGROUND);
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(24, 30, 14, 30));
        titleLabel.setFont(Theme.TITLE_FONT);
        titleLabel.setForeground(Theme.TEXT);
        JLabel subtitle = new JLabel("Sistema desktop integrado com Spring Boot e Supabase");
        subtitle.setFont(Theme.BODY_FONT);
        subtitle.setForeground(Theme.TEXT_MUTED);
        JPanel titleBox = new JPanel(new GridLayout(2, 1));
        titleBox.setOpaque(false);
        titleBox.add(titleLabel);
        titleBox.add(subtitle);
        header.add(titleBox, BorderLayout.WEST);
        contentPanel.setOpaque(false);
        main.add(header, BorderLayout.NORTH);
        main.add(contentPanel, BorderLayout.CENTER);
        return main;
    }

    private void registerView(String name, JPanel view) { contentPanel.add(view, name); }

    private void showView(String name) {
        titleLabel.setText(name);
        buttons.forEach((k, b) -> b.setSelectedState(k.equals(name)));
        cardLayout.show(contentPanel, name);
        if ("Dashboard".equals(name)) {
            for (Component component : contentPanel.getComponents()) if (component instanceof DashboardView d) d.refresh();
        }
    }
}
