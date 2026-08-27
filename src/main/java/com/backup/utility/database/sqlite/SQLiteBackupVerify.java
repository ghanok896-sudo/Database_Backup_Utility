package com.backup.utility.database.sqlite;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SQLiteBackupVerify {

    public static void main(String[] args) {

        String backupFile =
                "backups/sqlite_test_backup_20260827_112309.db";

        String url =
                "jdbc:sqlite:" + backupFile;

        try (Connection connection =
                     DriverManager.getConnection(url);
             Statement statement =
                     connection.createStatement();
             ResultSet resultSet =
                     statement.executeQuery(
                             "SELECT id, name, email, department "
                                     + "FROM employees ORDER BY id")) {

            System.out.println("SQLite backup verification:");
            System.out.println("--------------------------------");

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

                System.out.println("--------------------------------");

                count++;
            }

            System.out.println(
                    "Total records: " + count
            );

        } catch (Exception e) {

            System.err.println(
                    "SQLite backup verification failed: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}