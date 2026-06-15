package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import model.Recommendation;
import service.RecommendationService;
import service.Session;

public class RecommendationsPanel extends JPanel {
    public RecommendationsPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(0xF2F9FF));

        JLabel title = new JLabel("🎯 AI Recommendations");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0x1C4F8A));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(title, BorderLayout.NORTH);

        JPanel recommendationsPanel = new JPanel();
        recommendationsPanel.setLayout(new BoxLayout(recommendationsPanel, BoxLayout.Y_AXIS));
        recommendationsPanel.setBackground(new Color(0xEAF7FF));

        List<Recommendation> recommendations = RecommendationService.generateRecommendations(
                Session.getUser().getId());

        if (recommendations.isEmpty()) {
            JLabel noRecs = new JLabel("Keep up your amazing work! No recommendations needed.");
            noRecs.setForeground(Color.WHITE);
            noRecs.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            recommendationsPanel.add(noRecs);
        } else {
            for (Recommendation rec : recommendations) {
                recommendationsPanel.add(createRecommendationCard(rec));
                recommendationsPanel.add(Box.createVerticalStrut(10));
            }
        }

        JScrollPane scroll = new JScrollPane(recommendationsPanel);
        scroll.setBackground(new Color(0xEAF7FF));
        scroll.getViewport().setBackground(new Color(0xEAF7FF));
        add(scroll, BorderLayout.CENTER);

        // Add popular items panel
        JPanel popularsPanel = new JPanel();
        popularsPanel.setLayout(new BoxLayout(popularsPanel, BoxLayout.Y_AXIS));
        popularsPanel.setBackground(new Color(0xEAF7FF));
        popularsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel popTitle = new JLabel("🔥 Popular Workouts & Foods");
        popTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        popTitle.setForeground(new Color(0x00C853));
        popularsPanel.add(popTitle);

        // Workouts
        JLabel workoutLabel = new JLabel("Top Workouts:");
        workoutLabel.setForeground(Color.WHITE);
        popularsPanel.add(workoutLabel);
        for (String workout : RecommendationService.getPopularWorkouts().subList(0, 3)) {
            JLabel item = new JLabel("• " + workout);
            item.setForeground(Color.LIGHT_GRAY);
            popularsPanel.add(item);
        }

        popularsPanel.add(Box.createVerticalStrut(10));

        // Foods
        JLabel foodLabel = new JLabel("Popular Foods:");
        foodLabel.setForeground(Color.WHITE);
        popularsPanel.add(foodLabel);
        for (String food : RecommendationService.getPopularFoods().subList(0, 3)) {
            JLabel item = new JLabel("• " + food);
            item.setForeground(Color.LIGHT_GRAY);
            popularsPanel.add(item);
        }

        add(popularsPanel, BorderLayout.SOUTH);
    }

    private JPanel createRecommendationCard(Recommendation rec) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(0xFFFFFF));
        card.setBorder(BorderFactory.createLineBorder(new Color(0x4A90E2), 1));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        String icon = rec.getType().equals("workout") ? "💪" : "🍎";
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        card.add(iconLabel, BorderLayout.WEST);

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setBackground(new Color(0xFFFFFF));

        JLabel titleLabel = new JLabel(rec.getTitle());
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(new Color(0x00C853));
        textPanel.add(titleLabel);

        JLabel reasonLabel = new JLabel(rec.getReason());
        reasonLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        reasonLabel.setForeground(Color.LIGHT_GRAY);
        textPanel.add(reasonLabel);

        card.add(textPanel, BorderLayout.CENTER);
        return card;
    }
}
