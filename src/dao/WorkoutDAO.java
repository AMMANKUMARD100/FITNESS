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
import com.mongodb.client.model.Accumulators;
import com.mongodb.client.model.Aggregates;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;

import database.MongoClientProvider;
import database.MongoIdGenerator;
import model.Workout;

public class WorkoutDAO {

    private MongoDatabase db() {
        return MongoClientProvider.getClient().getDatabase("fittrack_pro");
    }

    public void insert(Workout w) {
        MongoCollection<Document> coll = db().getCollection("workouts");
        int id = MongoIdGenerator.getNextSequence("workouts");
        Document doc = new Document("id", id)
                .append("userId", w.getUserId())
                .append("workoutName", w.getWorkoutName())
                .append("duration", w.getDuration())
                .append("caloriesBurned", w.getCaloriesBurned())
                .append("workoutDate", Date.from(w.getWorkoutDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        coll.insertOne(doc);
        w.setId(id);
    }

    public List<Workout> getAllByUser(int userId) {
        List<Workout> list = new ArrayList<>();
        MongoCollection<Document> coll = db().getCollection("workouts");
        for (Document d : coll.find(Filters.eq("userId", userId)).sort(Sorts.descending("workoutDate"))) {
            Workout w = new Workout();
            w.setId(d.getInteger("id"));
            w.setUserId(d.getInteger("userId"));
            w.setWorkoutName(d.getString("workoutName"));
            w.setDuration(d.getInteger("duration"));
            w.setCaloriesBurned(d.getDouble("caloriesBurned") != null ? d.getDouble("caloriesBurned") : 0.0);
            Date dt = d.getDate("workoutDate");
            if (dt != null)
                w.setWorkoutDate(dt.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            list.add(w);
        }
        return list;
    }

    public void update(Workout w) {
        MongoCollection<Document> coll = db().getCollection("workouts");
        Document update = new Document("$set", new Document()
                .append("workoutName", w.getWorkoutName())
                .append("duration", w.getDuration())
                .append("caloriesBurned", w.getCaloriesBurned())
                .append("workoutDate", Date.from(w.getWorkoutDate().atStartOfDay(ZoneId.systemDefault()).toInstant())));
        coll.updateOne(Filters.and(Filters.eq("id", w.getId()), Filters.eq("userId", w.getUserId())), update);
    }

    public void delete(int id, int userId) {
        MongoCollection<Document> coll = db().getCollection("workouts");
        coll.deleteOne(Filters.and(Filters.eq("id", id), Filters.eq("userId", userId)));
    }

    public int getCountByUser(int userId) {
        MongoCollection<Document> coll = db().getCollection("workouts");
        return (int) coll.countDocuments(Filters.eq("userId", userId));
    }

    public double getTodayCaloriesBurned(int userId) {
        MongoCollection<Document> coll = db().getCollection("workouts");
        LocalDate today = LocalDate.now();
        Date start = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(today.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
        Double sum = coll.aggregate(Arrays.asList(
                Aggregates.match(Filters.and(Filters.eq("userId", userId), Filters.gte("workoutDate", start),
                        Filters.lt("workoutDate", end))),
                Aggregates.group(null, Accumulators.sum("total", "$caloriesBurned")))).first() != null
                        ? coll.aggregate(Arrays.asList(
                                Aggregates.match(Filters.and(Filters.eq("userId", userId),
                                        Filters.gte("workoutDate", start), Filters.lt("workoutDate", end))),
                                Aggregates.group(null, Accumulators.sum("total", "$caloriesBurned")))).first()
                                .getDouble("total")
                        : 0.0;
        return sum != null ? sum : 0.0;
    }

    public List<Object[]> getWeeklyWorkoutData(int userId) {
        List<Object[]> data = new ArrayList<>();
        MongoCollection<Document> coll = db().getCollection("workouts");
        LocalDate since = LocalDate.now().minusDays(6);
        Date start = Date.from(since.atStartOfDay(ZoneId.systemDefault()).toInstant());
        // aggregate by date string
        List<Document> agg = coll.aggregate(Arrays.asList(
                Aggregates.match(Filters.and(Filters.eq("userId", userId), Filters.gte("workoutDate", start))),
                Aggregates.project(new Document("day",
                        new Document("$dateToString",
                                new Document("format", "%Y-%m-%d").append("date", "$workoutDate")))
                        .append("duration", "$duration")),
                Aggregates.group("$day", Accumulators.sum("total_min", "$duration")),
                Aggregates.sort(new Document("_id", 1)))).into(new ArrayList<>());
        for (Document d : agg) {
            String day = d.getString("_id");
            Number total = (Number) d.get("total_min");
            data.add(new Object[] { day, total });
        }
        return data;
    }
}