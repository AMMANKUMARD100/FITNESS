package model;

import java.time.LocalDate;

/**
 * Tracks user activity streaks for motivation
 */
public class ActivityStreak {
    private int id;
    private int userId;
    private LocalDate startDate;
    private LocalDate endDate;
    private int currentStreak;
    private int maxStreak;

    public ActivityStreak() {
    }

    public ActivityStreak(int userId) {
        this.userId = userId;
        this.startDate = LocalDate.now();
        this.currentStreak = 1;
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public int getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(int currentStreak) {
        this.currentStreak = currentStreak;
    }

    public int getMaxStreak() {
        return maxStreak;
    }

    public void setMaxStreak(int maxStreak) {
        this.maxStreak = maxStreak;
    }

    public void incrementStreak() {
        this.currentStreak++;
        if (this.currentStreak > this.maxStreak) {
            this.maxStreak = this.currentStreak;
        }
    }

    public void resetStreak() {
        this.endDate = LocalDate.now();
        this.currentStreak = 0;
        this.startDate = LocalDate.now().plusDays(1);
    }
}
