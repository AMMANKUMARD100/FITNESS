package database;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.FindOneAndUpdateOptions;
import com.mongodb.client.model.ReturnDocument;

/**
 * Simple sequence generator for numeric IDs stored in `counters` collection.
 */
public class MongoIdGenerator {
    public static int getNextSequence(String name) {
        MongoDatabase db = MongoClientProvider.getClient().getDatabase("fittrack_pro");
        MongoCollection<Document> counters = db.getCollection("counters");
        Document filter = new Document("_id", name);
        Document update = new Document("$inc", new Document("seq", 1));
        FindOneAndUpdateOptions opts = new FindOneAndUpdateOptions().returnDocument(ReturnDocument.AFTER).upsert(true);
        Document doc = counters.findOneAndUpdate(filter, update, opts);
        if (doc == null) {
            // create initial
            counters.insertOne(new Document("_id", name).append("seq", 1));
            return 1;
        }
        return doc.getInteger("seq", 1);
    }
}
