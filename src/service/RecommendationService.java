package service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import dao.CalorieDAO;
import dao.WorkoutDAO;
import model.Recommendation;

/**
 * Service for AI-like recommendations and insights
 */
public class RecommendationService {

    public static List<Recommendation> generateRecommendations(int userId) {
        List<Recommendation> recommendations = new ArrayList<>();

        try {
            WorkoutDAO wdao = new WorkoutDAO();
            CalorieDAO cdao = new CalorieDAO();

            // Workout Recommendations
            int workoutCount = wdao.getCountByUser(userId);
            if (workoutCount == 0) {
                recommendations.add(new Recommendation(userId, "workout",
                        "Start with Cardio",
                        "Walking or Running for 20-30 minutes",
                        "You haven't logged any workouts yet. Start with low-impact cardio."));
            } else if (workoutCount < 5) {
                recommendations.add(new Recommendation(userId, "workout",
                        "Add Strength Training",
                        "Bodyweight exercises or gym weights",
                        "Build muscle to complement your cardio workouts."));
            }

            // Calorie Recommendations
            double dailyCalories = cdao.getTodaySum(userId);
            if (dailyCalories == 0) {
                recommendations.add(new Recommendation(userId, "meal",
                        "Log Your First Meal",
                        "Start tracking calories to understand your intake",
                        "Tracking calories helps maintain a healthy diet."));
            } else if (dailyCalories < 1000) {
                recommendations.add(new Recommendation(userId, "meal",
                        "Increase Protein Intake",
                        "Add protein-rich foods like chicken, fish, eggs",
                        "You need more calories and protein for fitness goals."));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return recommendations;
    }

    public static List<String> getPopularWorkouts() {
        return Arrays.asList(
                "Running",
                "Weight Lifting",
                "Swimming",
                "Cycling",
                "Yoga",
                "HIIT",
                "Push-ups",
                "Squats",
                "Jogging",
                "CrossFit");
    }

    public static List<String> getPopularFoods() {
        return Arrays.asList(
                "Chicken Breast (100g) - 165 cal",
                "Brown Rice (1 cup) - 215 cal",
                "Broccoli (1 cup) - 55 cal",
                "Salmon (100g) - 208 cal",
                "Egg (1 large) - 78 cal",
                "Almonds (1 oz) - 164 cal",
                "Apple (1 medium) - 95 cal",
                "Banana (1 medium) - 105 cal",
                "Greek Yogurt (100g) - 59 cal",
                "Sweet Potato (100g) - 86 cal");
    }
}
