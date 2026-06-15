package database;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import utils.ConfigManager;

/**
 * Provides a shared MongoClient configured from `config.properties`.
 */
public class MongoClientProvider {
    private static final MongoClient client;

    static {
        String uri = ConfigManager.get("mongo.uri", "mongodb://localhost:27017");
        ConnectionString connString = new ConnectionString(uri);
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connString)
                .build();
        client = MongoClients.create(settings);
    }

    public static MongoClient getClient() {
        return client;
    }
}
