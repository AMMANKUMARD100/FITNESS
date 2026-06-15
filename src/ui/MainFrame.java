package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import service.Session;

public class MainFrame extends JFrame {
    private CardLayout contentLayout;
    private JPanel contentPanel;
    private DashboardPanel dashboardPanel;

    public MainFrame() {
        setTitle("FitTrack Pro - Main Dashboard");
        setSize(1400, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(0xEAF7FF));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(0xB8D6F0)));
        sidebar.setPreferredSize(new Dimension(240, getHeight()));

        // Main Features
        JLabel mainSection = new JLabel("📌 MAIN");
        mainSection.setForeground(new Color(0x1C4F8A));
        mainSection.setFont(new Font("Segoe UI", Font.BOLD, 12));
        mainSection.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        sidebar.add(mainSection);

        addNavButton(sidebar, "Dashboard");
        addNavButton(sidebar, "Workouts");
        addNavButton(sidebar, "Calories");
        addNavButton(sidebar, "BMI Calculator");
        addNavButton(sidebar, "Water Intake");
        addNavButton(sidebar, "Goals");
        addNavButton(sidebar, "Reports");

        // Premium Features
        JLabel premiumSection = new JLabel("⭐ PREMIUM");
        premiumSection.setForeground(new Color(0x4A90E2));
        premiumSection.setFont(new Font("Segoe UI", Font.BOLD, 12));
        premiumSection.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        sidebar.add(premiumSection);

        addNavButton(sidebar, "Analytics");
        addNavButton(sidebar, "Recommendations");
        addNavButton(sidebar, "Achievements");
        addNavButton(sidebar, "Profile");

        sidebar.add(Box.createVerticalGlue());

        JButton logout = new RoundedButton("Logout");
        logout.setMaximumSize(new Dimension(200, 45));
        logout.addActionListener(e -> logout());
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(logout);
        add(sidebar, BorderLayout.WEST);

        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);
        dashboardPanel = new DashboardPanel();

        // Main features
        contentPanel.add(dashboardPanel, "dashboard");
        contentPanel.add(new WorkoutPanel(), "workouts");
        contentPanel.add(new CaloriePanel(), "calories");
        contentPanel.add(new BMIPanel(), "bmicalculator");
        contentPanel.add(new WaterPanel(), "waterintake");
        contentPanel.add(new GoalPanel(), "goals");
        contentPanel.add(new ReportPanel(), "reports");

        // Premium features
        contentPanel.add(new AnalyticsPanel(), "analytics");
        contentPanel.add(new RecommendationsPanel(), "recommendations");
        contentPanel.add(new AchievementsPanel(), "achievements");
        contentPanel.add(new ProfilePanel(), "profile");

        add(contentPanel, BorderLayout.CENTER);
        contentLayout.show(contentPanel, "dashboard");
    }

    private void addNavButton(JPanel sidebar, String text) {
        RoundedButton btn = new RoundedButton(text);
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setAlignmentX(CENTER_ALIGNMENT);
        btn.addActionListener(e -> {
            String panel = text.toLowerCase().replace(" ", "");
            contentLayout.show(contentPanel, panel);
            if (panel.equals("dashboard")) {
                dashboardPanel.refresh();
            }
        });
        sidebar.add(btn);
        sidebar.add(Box.createRigidArea(new Dimension(0, 8)));
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Session.logout();
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
}