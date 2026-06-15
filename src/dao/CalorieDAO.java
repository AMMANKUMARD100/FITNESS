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
import model.CalorieEntry;

public class CalorieDAO {

    private MongoDatabase db() {
        return MongoClientProvider.getClient().getDatabase("fittrack_pro");
    }

    public void insert(CalorieEntry ce) {
        MongoCollection<Document> coll = db().getCollection("calories");
        int id = MongoIdGenerator.getNextSequence("calories");
        Document doc = new Document("id", id)
                .append("userId", ce.getUserId())
                .append("foodName", ce.getFoodName())
                .append("calories", ce.getCalories())
                .append("mealType", ce.getMealType())
                .append("entryDate", Date.from(ce.getEntryDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        coll.insertOne(doc);
        ce.setId(id);
    }

    public List<CalorieEntry> getAllByUser(int userId) {
        List<CalorieEntry> list = new ArrayList<>();
        MongoCollection<Document> coll = db().getCollection("calories");
        for (Document d : coll.find(Filters.eq("userId", userId)).sort(Sorts.descending("entryDate"))) {
            CalorieEntry ce = new CalorieEntry();
            ce.setId(d.getInteger("id"));
            ce.setUserId(d.getInteger("userId"));
            ce.setFoodName(d.getString("foodName"));
            ce.setCalories(d.getDouble("calories") != null ? d.getDouble("calories") : 0.0);
            ce.setMealType(d.getString("mealType"));
            Date dt = d.getDate("entryDate");
            if (dt != null)
                ce.setEntryDate(dt.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
            list.add(ce);
        }
        return list;
    }

    public void update(CalorieEntry ce) {
        MongoCollection<Document> coll = db().getCollection("calories");
        Document update = new Document("$set", new Document()
                .append("foodName", ce.getFoodName())
                .append("calories", ce.getCalories())
                .append("mealType", ce.getMealType())
                .append("entryDate", Date.from(ce.getEntryDate().atStartOfDay(ZoneId.systemDefault()).toInstant())));
        coll.updateOne(Filters.and(Filters.eq("id", ce.getId()), Filters.eq("userId", ce.getUserId())), update);
    }

    public void delete(int id, int userId) {
        MongoCollection<Document> coll = db().getCollection("calories");
        coll.deleteOne(Filters.and(Filters.eq("id", id), Filters.eq("userId", userId)));
    }

    public double getTodaySum(int userId) {
        MongoCollection<Document> coll = db().getCollection("calories");
        LocalDate today = LocalDate.now();
        Date start = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(today.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant());
        Document res = coll.aggregate(Arrays.asList(
                Aggregates.match(Filters.and(Filters.eq("userId", userId), Filters.gte("entryDate", start),
                        Filters.lt("entryDate", end))),
                Aggregates.group(null, Accumulators.sum("total", "$calories")))).first();
        if (res != null)
            return res.getDouble("total");
        return 0.0;
    }

    public List<Object[]> getWeeklyCalorieData(int userId) {
        List<Object[]> data = new ArrayList<>();
        MongoCollection<Document> coll = db().getCollection("calories");
        LocalDate since = LocalDate.now().minusDays(6);
        Date start = Date.from(since.atStartOfDay(ZoneId.systemDefault()).toInstant());
        List<Document> agg = coll.aggregate(Arrays.asList(
                Aggregates.match(Filters.and(Filters.eq("userId", userId), Filters.gte("entryDate", start))),
                Aggregates.project(new Document("day",
                        new Document("$dateToString", new Document("format", "%Y-%m-%d").append("date", "$entryDate"))
                                .append("cal", "$calories"))),
                Aggregates.group("$day", Accumulators.sum("total_cal", "$cal")),
                Aggregates.sort(new Document("_id", 1)))).into(new ArrayList<>());
        for (Document d : agg) {
            String day = d.getString("_id");
            Number total = (Number) d.get("total_cal");
            data.add(new Object[] { day, total });
        }
        return data;
    }
}