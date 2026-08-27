package com.backup.utility.database.sqlite;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class SQLiteRestoreService {

    public void restore(String backupFile, String restoreFile) {

        Path source = Path.of(backupFile);
        Path destination = Path.of(restoreFile);

        if (!Files.exists(source)) {
            System.err.println(
                    "SQLite backup file not found: " + source
            );
            return;
        }

        try {

            if (destination.getParent() != null) {
                Files.createDirectories(
                        destination.getParent()
                );
            }

            Files.copy(
                    source,
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            long fileSize = Files.size(destination);

            System.out.println();
            System.out.println(
                    "SQLite restore completed successfully."
            );
            System.out.println(
                    "Backup file  : " + source
            );
            System.out.println(
                    "Restore file : " + destination
            );
            System.out.println(
                    "File size    : " + fileSize + " bytes"
            );

        } catch (IOException e) {

            System.err.println(
                    "SQLite restore failed: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        String backupFile =
                "backups/sqlite_test_backup_20260827_112309.db";

        String restoreFile =
                "sqlite-data/restored_test.db";

        System.out.println(
                "Starting SQLite restore..."
        );

        SQLiteRestoreService service =
                new SQLiteRestoreService();

        service.restore(
                backupFile,
                restoreFile
        );
    }
}