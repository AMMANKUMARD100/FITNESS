package model;

import java.time.LocalDate;

/**
 * Represents user achievements and badges for motivation
 */
public class Achievement {
    private int id;
    private int userId;
    private String title;
    private String description;
    private String badge; // Emoji or icon representation
    private LocalDate unlockedDate;

    public enum AchievementType {
        FIRST_WORKOUT("🏋️", "First Workout", "Completed your first workout"),
        WEEK_WARRIOR("🔥", "Week Warrior", "7 consecutive days of activity"),
        CALORIE_WATCHER("📊", "Calorie Watcher", "Logged 100 meals"),
        WATER_MASTER("💧", "Water Master", "Drank 100 glasses of water"),
        GOAL_ACHIEVER("🎯", "Goal Achiever", "Reached a fitness goal"),
        CENTURY("💯", "Century Club", "Completed 100 workouts"),
        CONSISTENT("⭐", "Consistency King", "30-day streak"),
        BMI_CHANGER("📈", "Shape Shifter", "Improved BMI by 2 points");

        private final String emoji;
        private final String title;
        private final String description;

        AchievementType(String emoji, String title, String description) {
            this.emoji = emoji;
            this.title = title;
            this.description = description;
        }

        public String getEmoji() {
            return emoji;
        }

        public String getTitle() {
            return title;
        }

        public String getDescription() {
            return description;
        }
    }

    public Achievement() {
    }

    public Achievement(int userId, AchievementType type) {
        this.userId = userId;
        this.title = type.getTitle();
        this.description = type.getDescription();
        this.badge = type.getEmoji();
        this.unlockedDate = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBadge() {
        return badge;
    }

    public void setBadge(String badge) {
        this.badge = badge;
    }

    public LocalDate getUnlockedDate() {
        return unlockedDate;
    }

    public void setUnlockedDate(LocalDate unlockedDate) {
        this.unlockedDate = unlockedDate;
    }
}
