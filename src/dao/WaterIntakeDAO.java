package dao;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

import database.MongoClientProvider;
import database.MongoIdGenerator;
import model.WaterIntake;

public class WaterIntakeDAO {

    private MongoDatabase db() {
        return MongoClientProvider.getClient().getDatabase("fittrack_pro");
    }

    public WaterIntake getToday(int userId) {
        MongoCollection<Document> coll = db().getCollection("water_intake");
        LocalDate today = LocalDate.now();
        Date start = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Document d = coll.find(Filters.and(Filters.eq("userId", userId), Filters.gte("intakeDate", start))).first();
        if (d == null)
            return null;
        WaterIntake wi = new WaterIntake();
        wi.setId(d.getInteger("id"));
        wi.setUserId(d.getInteger("userId"));
        wi.setGlasses(d.getInteger("glasses"));
        Date dt = d.getDate("intakeDate");
        if (dt != null)
            wi.setIntakeDate(dt.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        return wi;
    }

    public void upsertToday(int userId, int glasses) {
        MongoCollection<Document> coll = db().getCollection("water_intake");
        LocalDate today = LocalDate.now();
        Date start = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Document existing = coll.find(Filters.and(Filters.eq("userId", userId), Filters.gte("intakeDate", start)))
                .first();
        if (existing != null) {
            coll.updateOne(Filters.eq("id", existing.getInteger("id")),
                    new Document("$set", new Document("glasses", glasses)));
        } else {
            int id = MongoIdGenerator.getNextSequence("water_intake");
            Document doc = new Document("id", id)
                    .append("userId", userId)
                    .append("glasses", glasses)
                    .append("intakeDate", start);
            coll.insertOne(doc);
        }
    }
}