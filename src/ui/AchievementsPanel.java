package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import dao.AchievementDAO;
import model.Achievement;
import service.Session;

public class AchievementsPanel extends JPanel {
    private AchievementDAO achievementDAO = new AchievementDAO();

    public AchievementsPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(0xF2F9FF));

        JLabel title = new JLabel("🏆 Your Achievements");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(0x1C4F8A));
        title.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(title, BorderLayout.NORTH);

        JPanel achievementsPanel = new JPanel();
        achievementsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));
        achievementsPanel.setBackground(new Color(0xEAF7FF));

        try {
            List<Achievement> achievements = achievementDAO.getByUser(Session.getUser().getId());
            if (achievements.isEmpty()) {
                JLabel emptyLabel = new JLabel("Complete workouts and track calories to unlock achievements!");
                emptyLabel.setForeground(Color.WHITE);
                emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                achievementsPanel.add(emptyLabel);
            } else {
                for (Achievement achievement : achievements) {
                    JPanel card = createAchievementCard(achievement);
                    achievementsPanel.add(card);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane scroll = new JScrollPane(achievementsPanel);
        scroll.setBackground(new Color(0xEAF7FF));
        scroll.getViewport().setBackground(new Color(0xEAF7FF));
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel createAchievementCard(Achievement achievement) {
        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(150, 150));
        card.setBackground(new Color(0xEAF7FF));
        card.setBorder(BorderFactory.createLineBorder(new Color(0x4A90E2), 2));

        JLabel emoji = new JLabel(achievement.getBadge(), SwingConstants.CENTER);
        emoji.setFont(new Font("Segoe UI", Font.PLAIN, 48));
        card.add(emoji, BorderLayout.NORTH);

        JLabel titleLabel = new JLabel(achievement.getTitle(), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        titleLabel.setForeground(new Color(0x00E5FF));
        titleLabel.setPreferredSize(new Dimension(150, 30));
        card.add(titleLabel, BorderLayout.CENTER);

        JLabel dateLabel = new JLabel(achievement.getUnlockedDate().toString(), SwingConstants.CENTER);
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        dateLabel.setForeground(Color.GRAY);
        card.add(dateLabel, BorderLayout.SOUTH);

        return card;
    }
}
