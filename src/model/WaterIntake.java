package model;

import java.time.LocalDate;

public class WaterIntake {
    private int id;
    private int userId;
    private int glasses;
    private LocalDate intakeDate;

    public WaterIntake() {}

    public WaterIntake(int id, int userId, int glasses, LocalDate intakeDate) {
        this.id = id;
        this.userId = userId;
        this.glasses = glasses;
        this.intakeDate = intakeDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getGlasses() { return glasses; }
    public void setGlasses(int glasses) { this.glasses = glasses; }
    public LocalDate getIntakeDate() { return intakeDate; }
    public void setIntakeDate(LocalDate intakeDate) { this.intakeDate = intakeDate; }
}