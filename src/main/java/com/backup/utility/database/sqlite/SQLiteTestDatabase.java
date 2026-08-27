package com.backup.utility.database.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SQLiteTestDatabase {

    public static void main(String[] args) {

        String url = "jdbc:sqlite:sqlite-data/test.db";

        try (Connection connection = DriverManager.getConnection(url);
             Statement statement = connection.createStatement()) {

            // Create employees table if it does not already exist
            statement.execute("""
                    CREATE TABLE IF NOT EXISTS employees (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL,
                        email TEXT NOT NULL,
                        department TEXT
                    )
                    """);

            // Remove existing test records to prevent duplicates
            statement.executeUpdate("DELETE FROM employees");

            // Insert exactly 3 test records
            statement.executeUpdate("""
                    INSERT INTO employees
                    (name, email, department)
                    VALUES
                    ('Hanok', 'hanok@example.com', 'IT'),
                    ('Rahul', 'rahul@example.com', 'HR'),
                    ('Priya', 'priya@example.com', 'Finance')
                    """);

            System.out.println("SQLite test database created successfully.");
            System.out.println("Database: sqlite-data/test.db");

        } catch (Exception e) {

            System.err.println(
                    "SQLite database creation failed: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}