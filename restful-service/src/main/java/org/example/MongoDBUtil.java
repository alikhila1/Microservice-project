package org.example;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDBUtil {
    private static final String URI = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "product_database";

    private static MongoClient mongoClient = MongoClients.create(URI);
    private static MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);

    public static MongoCollection<Document> getCollection(String collectionName) {
        return database.getCollection(collectionName);
    }


}



