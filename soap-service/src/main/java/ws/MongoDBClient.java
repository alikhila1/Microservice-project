package ws;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDBClient {
    //private static final String URI = "mongodb://localhost:27017"; // Adresse de votre MongoDB
    //private static final String DATABASE_NAME = "product_database"; // Nom de votre base de données
    //private static final String COLLECTION_NAME = "pc_portable"; // Nom de votre collection

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public MongoDBClient() {
    	MongoClient mongoClient = MongoClients.create("mongodb://mongodb:27017");
    	database = mongoClient.getDatabase("product_database");
        collection = database.getCollection("tablettes");
    }

    public MongoCollection<Document> getCollection() {
        return collection;
    }

    public void close() {
        mongoClient.close();
    }
}

