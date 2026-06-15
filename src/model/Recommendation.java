package model;

/**
 * Provides AI-like workout and meal recommendations
 */
public class Recommendation {
    private int id;
    private int userId;
    private String type; // "workout" or "meal"
    private String title;
    private String description;
    private String reason;

    public Recommendation() {
    }

    public Recommendation(int userId, String type, String title, String description, String reason) {
        this.userId = userId;
        this.type = type;
        this.title = title;
        this.description = description;
        this.reason = reason;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
