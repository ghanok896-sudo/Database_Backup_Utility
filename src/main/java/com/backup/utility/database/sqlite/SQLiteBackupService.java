package com.backup.utility.database.sqlite;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SQLiteBackupService {

    private static final String DATABASE_FILE =
            "sqlite-data/test.db";

    private static final String BACKUP_DIRECTORY =
            "backups";

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    public void backup() {

        Path source = Path.of(DATABASE_FILE);

        if (!Files.exists(source)) {
            System.err.println(
                    "SQLite database file not found: "
                            + source
            );
            return;
        }

        try {

            Files.createDirectories(
                    Path.of(BACKUP_DIRECTORY)
            );

            String timestamp =
                    LocalDateTime.now()
                            .format(TIMESTAMP_FORMAT);

            Path backupFile = Path.of(
                    BACKUP_DIRECTORY,
                    "sqlite_test_backup_"
                            + timestamp
                            + ".db"
            );

            Files.copy(
                    source,
                    backupFile,
                    StandardCopyOption.REPLACE_EXISTING
            );

            long fileSize =
                    Files.size(backupFile);

            System.out.println();
            System.out.println(
                    "SQLite backup completed successfully."
            );
            System.out.println(
                    "Database    : SQLITE"
            );
            System.out.println(
                    "Source file : " + source
            );
            System.out.println(
                    "Backup file : " + backupFile
            );
            System.out.println(
                    "File size   : " + fileSize + " bytes"
            );
            System.out.println(
                    "Completed at: "
                            + LocalDateTime.now()
            );

        } catch (IOException e) {

            System.err.println(
                    "SQLite backup failed: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Starting SQLite backup..."
        );

        SQLiteBackupService service =
                new SQLiteBackupService();

        service.backup();
    }
}