package service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Advanced analytics service for fitness insights
 */
public class AnalyticsService {

    public static class FitnessMetrics {
        public int totalWorkouts;
        public double averageDailyCalories;
        public double totalCaloriesBurned;
        public double bmiChange;
        public long daysSinceLastWorkout;
        public double weeklyAverageWorkouts;
        public double consistencyScore; // 0-100

        public FitnessMetrics() {
        }

        public String getInsight() {
            if (consistencyScore >= 80) {
                return "🔥 Excellent consistency! Keep up the amazing work!";
            } else if (consistencyScore >= 60) {
                return "⭐ Good progress! Try to be more consistent.";
            } else if (consistencyScore >= 40) {
                return "💪 You're on the right track. Stay motivated!";
            } else {
                return "🎯 Let's get back on track! Start with small goals.";
            }
        }
    }

    public static FitnessMetrics calculateMetrics(int workoutCount, double avgDailyCalories,
            double totalBurned, double bmiChange,
            LocalDate lastWorkout) {
        FitnessMetrics metrics = new FitnessMetrics();
        metrics.totalWorkouts = workoutCount;
        metrics.averageDailyCalories = avgDailyCalories;
        metrics.totalCaloriesBurned = totalBurned;
        metrics.bmiChange = bmiChange;
        metrics.daysSinceLastWorkout = lastWorkout != null ? ChronoUnit.DAYS.between(lastWorkout, LocalDate.now()) : -1;
        metrics.weeklyAverageWorkouts = workoutCount > 0 ? workoutCount / 4.0 : 0;

        // Calculate consistency score (0-100)
        metrics.consistencyScore = calculateConsistency(workoutCount, metrics.daysSinceLastWorkout);

        return metrics;
    }

    private static double calculateConsistency(int workoutCount, long daysSinceLastWorkout) {
        double score = 0;

        // Points for total workouts
        score += Math.min(workoutCount * 5, 50);

        // Points for recent activity
        if (daysSinceLastWorkout <= 1)
            score += 30;
        else if (daysSinceLastWorkout <= 3)
            score += 20;
        else if (daysSinceLastWorkout <= 7)
            score += 10;

        // Points for frequency
        score += Math.min(20, 20); // Can be enhanced with streak data

        return Math.min(score, 100);
    }

    public static String getWorkoutSuggestion(int workoutCount) {
        if (workoutCount == 0) {
            return "Start with 3 workouts per week for best results!";
        } else if (workoutCount < 10) {
            return "You're building momentum! Aim for 3-5 workouts weekly.";
        } else if (workoutCount < 30) {
            return "Great consistency! Consider varying your workout types.";
        } else {
            return "You're a fitness pro! Keep challenging yourself.";
        }
    }

    public static String getCalorieSuggestion(double avgCalories, double targetCalories) {
        if (avgCalories < targetCalories * 0.8) {
            return "You're eating less than recommended. Increase portions!";
        } else if (avgCalories > targetCalories * 1.2) {
            return "You're exceeding your calorie goal. Watch your portions!";
        } else {
            return "Perfect! You're within your calorie goal range.";
        }
    }
}
