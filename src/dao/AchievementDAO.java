package dao;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

import database.MongoClientProvider;
import database.MongoIdGenerator;
import model.Achievement;

public class AchievementDAO {

    private MongoDatabase db() {
        return MongoClientProvider.getClient().getDatabase("fittrack_pro");
    }

    public void unlock(Achievement achievement) {
        MongoCollection<Document> coll = db().getCollection("achievements");
        int id = MongoIdGenerator.getNextSequence("achievements");
        Document doc = new Document("id", id)
                .append("userId", achievement.getUserId())
                .append("title", achievement.getTitle())
                .append("description", achievement.getDescription())
                .append("badge", achievement.getBadge())
                .append("unlockedDate",
                        Date.from(achievement.getUnlockedDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        coll.insertOne(doc);
    }

    public List<Achievement> getByUser(int userId) {
        List<Achievement> achievements = new ArrayList<>();
        MongoCollection<Document> coll = db().getCollection("achievements");
        for (Document d : coll.find(Filters.eq("userId", userId)).sort(new Document("unlockedDate", -1))) {
            Achievement a = new Achievement();
            a.setId(d.getInteger("id"));
            a.setUserId(d.getInteger("userId"));
            a.setTitle(d.getString("title"));
            a.setDescription(d.getString("description"));
            a.setBadge(d.getString("badge"));
            Date dt = d.getDate("unlockedDate");
            if (dt != null)
                a.setUnlockedDate(dt.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            achievements.add(a);
        }
        return achievements;
    }

    public boolean hasAchievement(int userId, String title) {
        MongoCollection<Document> coll = db().getCollection("achievements");
        return coll.countDocuments(Filters.and(Filters.eq("userId", userId), Filters.eq("title", title))) > 0;
    }
}
