package com.backup.utility.database.mongodb;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoDBTestData {

    public static void main(String[] args) {

        String connectionString =
                "mongodb://127.0.0.1:27017";

        try (MongoClient mongoClient =
                     MongoClients.create(connectionString)) {

            MongoDatabase database =
                    mongoClient.getDatabase("backup_test");

            Document testDocument =
                    new Document("name", "Backup Test User")
                            .append("email", "backup@test.com")
                            .append("status", "ACTIVE")
                            .append("createdBy", "Database Backup Utility");

            database.getCollection("test_data")
                    .insertOne(testDocument);

            System.out.println(
                    "MongoDB test data inserted successfully."
            );

            System.out.println(
                    "Database   : backup_test"
            );

            System.out.println(
                    "Collection : test_data"
            );

            System.out.println(
                    "Document   : " + testDocument
            );

        } catch (Exception e) {

            System.err.println(
                    "Failed to insert MongoDB test data."
            );

            System.err.println(
                    "Error: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}