package dao;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Filters;

import database.MongoClientProvider;
import database.MongoIdGenerator;
import model.FitnessGoal;

public class GoalDAO {

    private MongoDatabase db() {
        return MongoClientProvider.getClient().getDatabase("fittrack_pro");
    }

    public FitnessGoal getByUser(int userId) {
        MongoCollection<Document> coll = db().getCollection("fitness_goals");
        Document d = coll.find(Filters.eq("userId", userId)).first();
        if (d == null)
            return null;
        FitnessGoal g = new FitnessGoal();
        g.setId(d.getInteger("id"));
        g.setUserId(d.getInteger("userId"));
        g.setTargetWeight(d.getDouble("targetWeight") != null ? d.getDouble("targetWeight") : 0.0);
        Date sd = d.getDate("startDate");
        if (sd != null)
            g.setStartDate(sd.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        Date ed = d.getDate("endDate");
        if (ed != null)
            g.setEndDate(ed.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        return g;
    }

    public void setGoal(FitnessGoal goal) {
        MongoCollection<Document> coll = db().getCollection("fitness_goals");
        Document existing = coll.find(Filters.eq("userId", goal.getUserId())).first();
        Document doc = new Document("userId", goal.getUserId())
                .append("targetWeight", goal.getTargetWeight())
                .append("startDate", Date.from(goal.getStartDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        if (goal.getEndDate() != null)
            doc.append("endDate", Date.from(goal.getEndDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        if (existing != null) {
            coll.updateOne(Filters.eq("userId", goal.getUserId()), new Document("$set", doc));
        } else {
            int id = MongoIdGenerator.getNextSequence("fitness_goals");
            doc.append("id", id);
            coll.insertOne(doc);
        }
    }

    public List<Object[]> getWeightProgressData(int userId) {
        List<Object[]> data = new ArrayList<>();
        MongoCollection<Document> coll = db().getCollection("user_weight_history");
        LocalDate since = LocalDate.now().minusDays(30);
        Date start = Date.from(since.atStartOfDay(ZoneId.systemDefault()).toInstant());
        List<Document> agg = coll.aggregate(Arrays.asList(
                Aggregates.match(Filters.and(Filters.eq("userId", userId), Filters.gte("createdAt", start))),
                Aggregates.project(new Document("date",
                        new Document("$dateToString", new Document("format", "%m-%d").append("date", "$createdAt"))
                                .append("weight", "$weight"))),
                Aggregates.project(new Document("date", 1).append("weight", 1)),
                Aggregates.sort(new Document("createdAt", 1)))).into(new ArrayList<>());
        for (Document d : agg) {
            String date = d.getString("date");
            Number weight = (Number) d.get("weight");
            data.add(new Object[] { date, weight });
        }
        return data;
    }
}