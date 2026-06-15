package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dao.GoalDAO;
import model.FitnessGoal;
import service.Session;

public class GoalPanel extends JPanel {
    private JTextField targetField;
    private JLabel currentWeightLabel, progressLabel;
    private GoalDAO goalDAO = new GoalDAO();

    public GoalPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(0xF2F9FF));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel title = new JLabel("Fitness Goal Tracker");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(0x1C4F8A));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(title, gbc);

        currentWeightLabel = new JLabel();
        currentWeightLabel.setForeground(new Color(0x2D4E7A));
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        add(currentWeightLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        add(new JLabel("Target Weight (kg):"), gbc);
        targetField = new JTextField(10);
        gbc.gridx = 1;
        add(targetField, gbc);

        RoundedButton setBtn = new RoundedButton("Set Goal");
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(setBtn, gbc);

        progressLabel = new JLabel("Progress: --");
        progressLabel.setForeground(new Color(0x2D4E7A));
        progressLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gbc.gridy = 4;
        add(progressLabel, gbc);

        setBtn.addActionListener(e -> setGoal());
        loadGoal();
    }

    private void loadGoal() {
        try {
            FitnessGoal goal = goalDAO.getByUser(Session.getUser().getId());
            double currentWeight = Session.getUser().getWeight();
            currentWeightLabel.setText("Current Weight: " + currentWeight + " kg");
            if (goal != null) {
                targetField.setText(String.valueOf(goal.getTargetWeight()));
                double progress = Math.max(0, Math.min(100, (1 - (currentWeight / goal.getTargetWeight())) * 100));
                progressLabel
                        .setText(String.format("Progress: %.1f%% towards %.1f kg", progress, goal.getTargetWeight()));
            } else {
                progressLabel.setText("No goal set");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setGoal() {
        try {
            double target = Double.parseDouble(targetField.getText());
            FitnessGoal goal = new FitnessGoal();
            goal.setUserId(Session.getUser().getId());
            goal.setTargetWeight(target);
            goal.setStartDate(LocalDate.now());
            goal.setEndDate(null);
            goalDAO.setGoal(goal);
            loadGoal();
            JOptionPane.showMessageDialog(this, "Goal saved!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }
}