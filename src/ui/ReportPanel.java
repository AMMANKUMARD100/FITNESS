package ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JPanel;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import dao.CalorieDAO;
import dao.GoalDAO;
import dao.WorkoutDAO;
import service.Session;

public class ReportPanel extends JPanel {
    public ReportPanel() {
        setLayout(new GridLayout(1, 3));
        setBackground(new Color(0xF2F9FF));
        add(createWorkoutChart());
        add(createCalorieChart());
        add(createWeightChart());
    }

    private ChartPanel createWorkoutChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        WorkoutDAO wdao = new WorkoutDAO();
        try {
            if (Session.getUser() != null) {
                List<Object[]> data = wdao.getWeeklyWorkoutData(Session.getUser().getId());
                for (Object[] row : data) {
                    dataset.addValue((Number) row[1], "Minutes", (String) row[0]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        JFreeChart chart = ChartFactory.createBarChart("Weekly Workouts", "Day", "Minutes", dataset);
        chart.setBackgroundPaint(new Color(0xF2F9FF));
        chart.getCategoryPlot().setBackgroundPaint(new Color(0xEAF7FF));
        ChartPanel cp = new ChartPanel(chart);
        cp.setPreferredSize(new Dimension(300, 250));
        return cp;
    }

    private ChartPanel createCalorieChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        CalorieDAO cdao = new CalorieDAO();
        try {
            if (Session.getUser() != null) {
                List<Object[]> calData = cdao.getWeeklyCalorieData(Session.getUser().getId());
                for (Object[] row : calData) {
                    dataset.addValue((Number) row[1], "Consumed", (String) row[0]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        JFreeChart chart = ChartFactory.createBarChart("Weekly Calories", "Day", "Calories", dataset);
        chart.setBackgroundPaint(new Color(0xF2F9FF));
        chart.getCategoryPlot().setBackgroundPaint(new Color(0xEAF7FF));
        ChartPanel cp = new ChartPanel(chart);
        cp.setPreferredSize(new Dimension(300, 250));
        return cp;
    }

    private ChartPanel createWeightChart() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        GoalDAO gdao = new GoalDAO();
        try {
            if (Session.getUser() != null) {
                List<Object[]> weightData = gdao.getWeightProgressData(Session.getUser().getId());
                for (Object[] row : weightData) {
                    dataset.addValue((Number) row[1], "Weight (kg)", (String) row[0]);
                }
                if (weightData.isEmpty()) {
                    dataset.addValue(Session.getUser().getWeight(), "Weight (kg)", "Today");
                }
            }
        } catch (Exception e) {
            if (Session.getUser() != null) {
                dataset.addValue(Session.getUser().getWeight(), "Weight (kg)", "Today");
            }
        }
        JFreeChart chart = ChartFactory.createLineChart("Weight Trend", "Date", "Weight (kg)", dataset);
        chart.setBackgroundPaint(new Color(0xF2F9FF));
        chart.getCategoryPlot().setBackgroundPaint(new Color(0xEAF7FF));
        ChartPanel cp = new ChartPanel(chart);
        cp.setPreferredSize(new Dimension(300, 250));
        return cp;
    }
}