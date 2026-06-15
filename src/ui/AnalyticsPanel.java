package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import dao.CalorieDAO;
import dao.WorkoutDAO;
import service.AnalyticsService;
import service.Session;

public class AnalyticsPanel extends JPanel {
    public AnalyticsPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(0xF2F9FF));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;

        JLabel title = new JLabel("📊 Fitness Analytics");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0x1C4F8A));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        try {
            WorkoutDAO wdao = new WorkoutDAO();
            CalorieDAO cdao = new CalorieDAO();
            int workoutCount = wdao.getCountByUser(Session.getUser().getId());
            double avgCalories = cdao.getTodaySum(Session.getUser().getId());
            double totalBurned = wdao.getTodayCaloriesBurned(Session.getUser().getId());

            AnalyticsService.FitnessMetrics metrics = AnalyticsService.calculateMetrics(
                    workoutCount, avgCalories, totalBurned, 0, LocalDate.now());

            gbc.gridwidth = 1;
            gbc.gridy = 1;
            addMetricCard(metrics.totalWorkouts, "Total Workouts", new Color(0x00C853));
            gbc.gridx = 1;
            addMetricCard((int) metrics.averageDailyCalories, "Avg Daily Calories", new Color(0xFF5722));
            gbc.gridx = 0;
            gbc.gridy = 2;
            addMetricCard((int) metrics.consistencyScore, "Consistency Score", new Color(0x2196F3));
            gbc.gridx = 1;
            addMetricCard((int) metrics.weeklyAverageWorkouts, "Weekly Average", new Color(0x9C27B0));

            // Insight Panel
            JPanel insightPanel = new JPanel();
            insightPanel.setLayout(new BoxLayout(insightPanel, BoxLayout.Y_AXIS));
            insightPanel.setBackground(new Color(0xEAF7FF));
            insightPanel.setBorder(BorderFactory.createLineBorder(new Color(0xB8D6F0), 1));

            JLabel insightTitle = new JLabel("💡 AI Insights");
            insightTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
            insightTitle.setForeground(new Color(0x1C4F8A));
            insightPanel.add(insightTitle);

            JLabel insightText = new JLabel("<html>" + metrics.getInsight() + "</html>");
            insightText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            insightText.setForeground(new Color(0x2D4E7A));
            insightPanel.add(insightText);

            JLabel suggestion = new JLabel("<html>" + AnalyticsService.getWorkoutSuggestion(workoutCount) + "</html>");
            suggestion.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            suggestion.setForeground(Color.LIGHT_GRAY);
            insightPanel.add(suggestion);

            gbc.gridy = 3;
            gbc.gridwidth = 2;
            gbc.gridx = 0;
            add(insightPanel, gbc);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addMetricCard(int value, String label, Color color) {
        GradientPanel card = new GradientPanel(color, new Color(0xD4EBFF));
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(200, 120));

        JLabel valueLabel = new JLabel(String.valueOf(value), SwingConstants.CENTER);
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        card.add(valueLabel, BorderLayout.CENTER);

        JLabel labelComponent = new JLabel(label, SwingConstants.CENTER);
        labelComponent.setForeground(Color.WHITE);
        labelComponent.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        card.add(labelComponent, BorderLayout.SOUTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        add(card, gbc);
    }
}
