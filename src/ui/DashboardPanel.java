package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import dao.CalorieDAO;
import dao.GoalDAO;
import dao.WorkoutDAO;
import model.FitnessGoal;
import model.User;
import service.Session;

public class DashboardPanel extends JPanel {
    private JLabel totalWorkouts, caloriesConsumed, caloriesBurned, bmiValue, goalProgress;

    public DashboardPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(0xF2F9FF));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;

        totalWorkouts = createCard("Total Workouts", "0", new Color(0x4A90E2), new Color(0xD4EBFF));
        caloriesConsumed = createCard("Calories Consumed Today", "0 kcal", new Color(0x56CCF2), new Color(0xD4EBFF));
        caloriesBurned = createCard("Calories Burned Today", "0 kcal", new Color(0x81C784), new Color(0xD4EBFF));
        bmiValue = createCard("BMI", "0.0", new Color(0xF7B267), new Color(0xD4EBFF));
        goalProgress = createCard("Goal Progress", "0%", new Color(0x4A90E2), new Color(0xD4EBFF));

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(totalWorkouts, gbc);
        gbc.gridx = 1;
        add(caloriesConsumed, gbc);
        gbc.gridx = 2;
        add(caloriesBurned, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(bmiValue, gbc);
        gbc.gridx = 1;
        add(goalProgress, gbc);

        refresh();
    }

    private JLabel createCard(String title, String value, Color gradStart, Color gradEnd) {
        GradientPanel card = new GradientPanel(gradStart, gradEnd);
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(200, 120));
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return valueLabel;
    }

    public void refresh() {
        User user = Session.getUser();
        if (user == null)
            return;
        int userId = user.getId();
        WorkoutDAO wdao = new WorkoutDAO();
        CalorieDAO cdao = new CalorieDAO();
        GoalDAO gdao = new GoalDAO();

        try {
            int wCount = wdao.getCountByUser(userId);
            double calConsumed = cdao.getTodaySum(userId);
            double calBurned = wdao.getTodayCaloriesBurned(userId);
            double weight = user.getWeight();
            double height = user.getHeight() / 100.0;
            double bmi = weight / (height * height);
            String bmiCat = "";
            if (bmi < 18.5)
                bmiCat = "Underweight";
            else if (bmi < 25)
                bmiCat = "Normal";
            else if (bmi < 30)
                bmiCat = "Overweight";
            else
                bmiCat = "Obese";

            totalWorkouts.setText(String.valueOf(wCount));
            caloriesConsumed.setText(String.format("%.0f kcal", calConsumed));
            caloriesBurned.setText(String.format("%.0f kcal", calBurned));
            bmiValue.setText(String.format("%.1f (%s)", bmi, bmiCat));

            FitnessGoal goal = gdao.getByUser(userId);
            if (goal != null && goal.getTargetWeight() > 0) {
                double progress = Math.max(0, Math.min(100, (1 - (weight / goal.getTargetWeight())) * 100));
                goalProgress.setText(String.format("%.0f%% towards %.1f kg", progress, goal.getTargetWeight()));
            } else {
                goalProgress.setText("No goal set");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}