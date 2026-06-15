package model;

import java.time.LocalDate;

public class Workout {
    private int id;
    private int userId;
    private String workoutName;
    private int duration;
    private double caloriesBurned;
    private LocalDate workoutDate;

    public Workout() {}

    public Workout(int id, int userId, String workoutName, int duration,
                   double caloriesBurned, LocalDate workoutDate) {
        this.id = id;
        this.userId = userId;
        this.workoutName = workoutName;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.workoutDate = workoutDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getWorkoutName() { return workoutName; }
    public void setWorkoutName(String workoutName) { this.workoutName = workoutName; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public double getCaloriesBurned() { return caloriesBurned; }
    public void setCaloriesBurned(double caloriesBurned) { this.caloriesBurned = caloriesBurned; }
    public LocalDate getWorkoutDate() { return workoutDate; }
    public void setWorkoutDate(LocalDate workoutDate) { this.workoutDate = workoutDate; }
}