package dao;

import java.time.ZoneId;
import java.util.Date;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

import database.MongoClientProvider;
import database.MongoIdGenerator;
import model.ActivityStreak;

public class ActivityStreakDAO {

    private MongoDatabase db() {
        return MongoClientProvider.getClient().getDatabase("fittrack_pro");
    }

    public ActivityStreak getByUser(int userId) {
        MongoCollection<Document> coll = db().getCollection("activity_streaks");
        Document d = coll.find(Filters.eq("userId", userId)).first();
        if (d == null)
            return null;
        ActivityStreak s = new ActivityStreak();
        s.setId(d.getInteger("id"));
        s.setUserId(d.getInteger("userId"));
        Date sd = d.getDate("startDate");
        if (sd != null)
            s.setStartDate(sd.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        Date ed = d.getDate("endDate");
        if (ed != null)
            s.setEndDate(ed.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        s.setCurrentStreak(d.getInteger("currentStreak", 1));
        s.setMaxStreak(d.getInteger("maxStreak", 1));
        return s;
    }

    public void create(ActivityStreak streak) {
        MongoCollection<Document> coll = db().getCollection("activity_streaks");
        int id = MongoIdGenerator.getNextSequence("activity_streaks");
        Document doc = new Document("id", id)
                .append("userId", streak.getUserId())
                .append("startDate", Date.from(streak.getStartDate().atStartOfDay(ZoneId.systemDefault()).toInstant()))
                .append("currentStreak", streak.getCurrentStreak())
                .append("maxStreak", streak.getMaxStreak());
        coll.insertOne(doc);
    }

    public void update(ActivityStreak streak) {
        MongoCollection<Document> coll = db().getCollection("activity_streaks");
        Document update = new Document("$set", new Document()
                .append("currentStreak", streak.getCurrentStreak())
                .append("maxStreak", streak.getMaxStreak())
                .append("endDate",
                        streak.getEndDate() != null
                                ? Date.from(streak.getEndDate().atStartOfDay(ZoneId.systemDefault()).toInstant())
                                : null));
        coll.updateOne(Filters.eq("userId", streak.getUserId()), update);
    }
}
