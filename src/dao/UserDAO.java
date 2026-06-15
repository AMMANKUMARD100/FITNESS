package dao;

import static com.mongodb.client.model.Filters.eq;

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import database.MongoClientProvider;
import database.MongoIdGenerator;
import model.User;
import utils.PasswordUtil;
import utils.ValidateUtil;

/** MongoDB-backed UserDAO. Preserves integer `id` via `counters` collection. */
public class UserDAO {

    private MongoDatabase db() {
        return MongoClientProvider.getClient().getDatabase("fittrack_pro");
    }

    public User register(User user) throws Exception {
        if (!ValidateUtil.isValidUsername(user.getUsername()))
            throw new Exception(ValidateUtil.getErrorMessage("username"));
        if (!ValidateUtil.isValidPassword(user.getPassword()))
            throw new Exception(ValidateUtil.getErrorMessage("password"));
        if (!ValidateUtil.isValidFullName(user.getFullName()))
            throw new Exception(ValidateUtil.getErrorMessage("fullName"));
        if (!ValidateUtil.isValidAge(String.valueOf(user.getAge())))
            throw new Exception(ValidateUtil.getErrorMessage("age"));
        if (!ValidateUtil.isValidWeight(String.valueOf(user.getWeight())))
            throw new Exception(ValidateUtil.getErrorMessage("weight"));
        if (!ValidateUtil.isValidHeight(String.valueOf(user.getHeight())))
            throw new Exception(ValidateUtil.getErrorMessage("height"));

        if (userExists(user.getUsername()))
            throw new Exception("Username already exists");

        MongoCollection<Document> users = db().getCollection("users");
        int nextId = MongoIdGenerator.getNextSequence("users");
        Document doc = new Document("id", nextId)
                .append("username", user.getUsername())
                .append("password", PasswordUtil.hashPassword(user.getPassword()))
                .append("fullName", user.getFullName())
                .append("age", user.getAge())
                .append("gender", user.getGender())
                .append("weight", user.getWeight())
                .append("height", user.getHeight())
                .append("createdAt", System.currentTimeMillis());
        users.insertOne(doc);
        user.setId(nextId);
        user.setPassword(null);
        return user;
    }

    public User login(String username, String password) {
        if (!ValidateUtil.isValidUsername(username) || !ValidateUtil.isValidPassword(password))
            return null;
        MongoCollection<Document> users = db().getCollection("users");
        Document doc = users.find(eq("username", username)).first();
        if (doc == null)
            return null;
        String storedHash = doc.getString("password");
        if (PasswordUtil.verifyPassword(password, storedHash)) {
            User u = new User();
            u.setId(doc.getInteger("id"));
            u.setUsername(doc.getString("username"));
            u.setFullName(doc.getString("fullName"));
            u.setAge(doc.getInteger("age", 0));
            u.setGender(doc.getString("gender"));
            u.setWeight(doc.getDouble("weight") != null ? doc.getDouble("weight") : 0.0);
            u.setHeight(doc.getDouble("height") != null ? doc.getDouble("height") : 0.0);
            return u;
        }
        return null;
    }

    private boolean userExists(String username) {
        MongoCollection<Document> users = db().getCollection("users");
        return users.countDocuments(eq("username", username)) > 0;
    }

    public void updateProfile(User user) throws Exception {
        if (!ValidateUtil.isValidFullName(user.getFullName()))
            throw new Exception(ValidateUtil.getErrorMessage("fullName"));
        if (!ValidateUtil.isValidAge(String.valueOf(user.getAge())))
            throw new Exception(ValidateUtil.getErrorMessage("age"));
        if (!ValidateUtil.isValidWeight(String.valueOf(user.getWeight())))
            throw new Exception(ValidateUtil.getErrorMessage("weight"));
        if (!ValidateUtil.isValidHeight(String.valueOf(user.getHeight())))
            throw new Exception(ValidateUtil.getErrorMessage("height"));

        MongoCollection<Document> users = db().getCollection("users");
        users.updateOne(eq("id", user.getId()), new Document("$set", new Document()
                .append("fullName", user.getFullName())
                .append("age", user.getAge())
                .append("gender", user.getGender())
                .append("weight", user.getWeight())
                .append("height", user.getHeight())));
    }
}