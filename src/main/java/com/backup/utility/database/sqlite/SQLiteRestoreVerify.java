package com.backup.utility.database.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SQLiteRestoreVerify {

    public static void main(String[] args) {

        String url =
                "jdbc:sqlite:sqlite-data/restored_test.db";

        String sql =
                "SELECT id, name, email, department "
                        + "FROM employees ORDER BY id";

        try (Connection connection =
                     DriverManager.getConnection(url);
             Statement statement =
                     connection.createStatement();
             ResultSet resultSet =
                     statement.executeQuery(sql)) {

            System.out.println(
                    "SQLite restored database verification:"
            );
            System.out.println(
                    "--------------------------------"
            );

            int count = 0;

            while (resultSet.next()) {

                System.out.println(
                        "ID         : "
                                + resultSet.getInt("id")
                );

                System.out.println(
                        "Name       : "
                                + resultSet.getString("name")
                );

                System.out.println(
                        "Email      : "
                                + resultSet.getString("email")
                );

                System.out.println(
                        "Department : "
                                + resultSet.getString("department")
                );

                System.out.println(
                        "--------------------------------"
                );

                count++;
            }

            System.out.println(
                    "Total records: " + count
            );

        } catch (Exception e) {

            System.err.println(
                    "SQLite restore verification failed: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}