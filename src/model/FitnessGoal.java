package model;

import java.time.LocalDate;

public class FitnessGoal {
    private int id;
    private int userId;
    private double targetWeight;
    private LocalDate startDate;
    private LocalDate endDate;

    public FitnessGoal() {}

    public FitnessGoal(int id, int userId, double targetWeight,
                       LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.userId = userId;
        this.targetWeight = targetWeight;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public double getTargetWeight() { return targetWeight; }
    public void setTargetWeight(double targetWeight) { this.targetWeight = targetWeight; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}