package com.backup.utility;

import com.backup.utility.backup.BackupManager;
import com.backup.utility.backup.BackupResult;
import com.backup.utility.backup.MongoDBBackupService;
import com.backup.utility.backup.MySQLBackupService;
import com.backup.utility.backup.PostgreSQLBackupService;
import com.backup.utility.config.DatabaseConfig;
import com.backup.utility.database.sqlite.SQLiteBackupService;
import com.backup.utility.database.sqlite.SQLiteRestoreService;
import com.backup.utility.restore.MongoDBRestoreService;
import com.backup.utility.restore.PostgreSQLRestoreService;
import com.backup.utility.restore.RestoreService;

import java.nio.file.Files;
import java.nio.file.Path;

public class Application {

    public static void main(String[] args) {

        printHeader();

        if (args.length == 0) {
            printUsage();
            return;
        }

        String command = args[0].toLowerCase();

        switch (command) {

            case "--help":
                printHelp();
                break;

            case "--mysql-backup":
                runMySQLBackup();
                break;

            case "--mysql-restore":
                runMySQLRestore(args);
                break;

            case "--postgresql-backup":
                runPostgreSQLBackup();
                break;

            case "--postgresql-restore":
                runPostgreSQLRestore(args);
                break;

            case "--mongodb-backup":
                runMongoDBBackup();
                break;

            case "--mongodb-restore":
                runMongoDBRestore(args);
                break;

            case "--sqlite-backup":
                runSQLiteBackup();
                break;

            case "--sqlite-restore":
                runSQLiteRestore(args);
                break;

            default:
                System.out.println(
                        "Unknown option: " + args[0]
                );
                System.out.println();
                printHelp();
        }
    }

    private static void printHeader() {

        System.out.println(
                "=========================================="
        );

        System.out.println(
                "     Database Backup Utility"
        );

        System.out.println(
                "=========================================="
        );
    }

    private static void printUsage() {

        System.out.println();
        System.out.println("Usage:");
        System.out.println();

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar --help"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar --mysql-backup"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar "
                        + "--mysql-restore <backup-file>"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar "
                        + "--postgresql-backup"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar "
                        + "--postgresql-restore <backup-file>"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar "
                        + "--mongodb-backup"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar "
                        + "--mongodb-restore <backup-directory>"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar "
                        + "--sqlite-backup"
        );

        System.out.println(
                "  java -jar database-backup-utility-1.0.0.jar "
                        + "--sqlite-restore <backup-file>"
        );
    }

    private static void printHelp() {

        System.out.println();
        System.out.println("Available commands:");
        System.out.println();

        System.out.println("  --help");
        System.out.println(
                "      Display this help message."
        );
        System.out.println();

        System.out.println("  --mysql-backup");
        System.out.println(
                "      Perform a MySQL database backup."
        );
        System.out.println();

        System.out.println(
                "  --mysql-restore <backup-file>"
        );
        System.out.println(
                "      Restore a MySQL database from a SQL backup file."
        );
        System.out.println();

        System.out.println("  --postgresql-backup");
        System.out.println(
                "      Perform a PostgreSQL database backup."
        );
        System.out.println();

        System.out.println(
                "  --postgresql-restore <backup-file>"
        );
        System.out.println(
                "      Restore a PostgreSQL database from a backup file."
        );
        System.out.println();

        System.out.println("  --mongodb-backup");
        System.out.println(
                "      Perform a MongoDB database backup."
        );
        System.out.println();

        System.out.println(
                "  --mongodb-restore <backup-directory>"
        );
        System.out.println(
                "      Restore a MongoDB database from a backup directory."
        );
        System.out.println();

        System.out.println("  --sqlite-backup");
        System.out.println(
                "      Perform a SQLite database backup."
        );
        System.out.println();

        System.out.println(
                "  --sqlite-restore <backup-file>"
        );
        System.out.println(
                "      Restore a SQLite database from a backup file."
        );
        System.out.println();
    }

    // =========================================================
    // MYSQL
    // =========================================================

    private static void runMySQLBackup() {

        System.out.println();
        System.out.println("Starting MySQL backup...");
        System.out.println();

        String password =
                System.getenv("BACKUP_MYSQL_PASSWORD");

        if (password == null || password.isBlank()) {

            System.err.println(
                    "ERROR: BACKUP_MYSQL_PASSWORD environment variable "
                            + "is not set."
            );

            return;
        }

        DatabaseConfig config =
                createMySQLConfig(
                        password,
                        "backup_test"
                );

        BackupManager backupManager =
                new BackupManager(
                        new MySQLBackupService()
                );

        executeAndPrintBackup(
                backupManager,
                config
        );
    }

    private static void runMySQLRestore(
            String[] args) {

        System.out.println();
        System.out.println("Starting MySQL restore...");
        System.out.println();

        if (args.length < 2) {

            System.err.println(
                    "ERROR: Backup file path is required."
            );

            System.err.println(
                    "Example:"
            );

            System.err.println(
                    "  --mysql-restore "
                            + "backups\\backup_test_backup_20260827_105447.sql"
            );

            return;
        }

        String password =
                System.getenv("BACKUP_MYSQL_PASSWORD");

        if (password == null || password.isBlank()) {

            System.err.println(
                    "ERROR: BACKUP_MYSQL_PASSWORD environment variable "
                            + "is not set."
            );

            return;
        }

        Path backupFile =
                Path.of(args[1]);

        if (!validateBackupFile(backupFile)) {
            return;
        }

        DatabaseConfig config =
                createMySQLConfig(
                        password,
                        "backup_restore_test"
                );

        try {

            new RestoreService().restore(
                    config,
                    backupFile
            );

            printRestoreSuccess(
                    "MYSQL",
                    backupFile,
                    null
            );

        } catch (Exception e) {

            printFailure(
                    "MySQL restore failed: "
                            + e.getMessage()
            );
        }
    }

    // =========================================================
    // POSTGRESQL
    // =========================================================

    private static void runPostgreSQLBackup() {

        System.out.println();
        System.out.println("Starting PostgreSQL backup...");
        System.out.println();

        String password =
                System.getenv("BACKUP_POSTGRESQL_PASSWORD");

        if (password == null || password.isBlank()) {

            System.err.println(
                    "ERROR: BACKUP_POSTGRESQL_PASSWORD "
                            + "environment variable is not set."
            );

            return;
        }

        DatabaseConfig config =
                createPostgreSQLConfig(
                        password,
                        "backup_test"
                );

        BackupManager backupManager =
                new BackupManager(
                        new PostgreSQLBackupService()
                );

        executeAndPrintBackup(
                backupManager,
                config
        );
    }

    private static void runPostgreSQLRestore(
            String[] args) {

        System.out.println();
        System.out.println("Starting PostgreSQL restore...");
        System.out.println();

        if (args.length < 2) {

            System.err.println(
                    "ERROR: Backup file path is required."
            );

            System.err.println(
                    "Example:"
            );

            System.err.println(
                    "  --postgresql-restore "
                            + "backups\\backup_test_backup.sql"
            );

            return;
        }

        String password =
                System.getenv("BACKUP_POSTGRESQL_PASSWORD");

        if (password == null || password.isBlank()) {

            System.err.println(
                    "ERROR: BACKUP_POSTGRESQL_PASSWORD "
                            + "environment variable is not set."
            );

            return;
        }

        Path backupFile =
                Path.of(args[1]);

        if (!validateBackupFile(backupFile)) {
            return;
        }

        DatabaseConfig config =
                createPostgreSQLConfig(
                        password,
                        "backup_restore_test"
                );

        try {

            new PostgreSQLRestoreService().restore(
                    config,
                    backupFile
            );

            printRestoreSuccess(
                    "POSTGRESQL",
                    backupFile,
                    null
            );

        } catch (Exception e) {

            printFailure(
                    "PostgreSQL restore failed: "
                            + e.getMessage()
            );
        }
    }

    // =========================================================
    // MONGODB
    // =========================================================

    private static void runMongoDBBackup() {

        System.out.println();
        System.out.println("Starting MongoDB backup...");
        System.out.println();

        String password =
                System.getenv("BACKUP_MONGODB_PASSWORD");

        DatabaseConfig config =
                createMongoDBConfig(
                        password,
                        "backup_test"
                );

        BackupManager backupManager =
                new BackupManager(
                        new MongoDBBackupService()
                );

        executeAndPrintBackup(
                backupManager,
                config
        );
    }

    private static void runMongoDBRestore(
            String[] args) {

        System.out.println();
        System.out.println("Starting MongoDB restore...");
        System.out.println();

        if (args.length < 2) {

            System.err.println(
                    "ERROR: Backup directory path is required."
            );

            System.err.println(
                    "Example:"
            );

            System.err.println(
                    "  --mongodb-restore "
                            + "backups\\backup_test_backup_20260827_120000"
            );

            return;
        }

        Path backupDirectory =
                Path.of(args[1]);

        if (!Files.exists(backupDirectory)) {

            System.err.println(
                    "ERROR: Backup directory does not exist:"
            );

            System.err.println(
                    "       " + backupDirectory
            );

            return;
        }

        DatabaseConfig config =
                createMongoDBConfig(
                        System.getenv("BACKUP_MONGODB_PASSWORD"),
                        "backup_restore_test"
                );

        try {

            new MongoDBRestoreService().restore(
                    config,
                    backupDirectory
            );

            printRestoreSuccess(
                    "MONGODB",
                    backupDirectory,
                    null
            );

        } catch (Exception e) {

            printFailure(
                    "MongoDB restore failed: "
                            + e.getMessage()
            );
        }
    }

    // =========================================================
    // SQLITE
    // =========================================================

    private static void runSQLiteBackup() {

        System.out.println();
        System.out.println("Starting SQLite backup...");
        System.out.println();

        try {

            SQLiteBackupService service =
                    new SQLiteBackupService();

            service.backup();

            System.out.println(
                    "Status       : SUCCESS"
            );

        } catch (Exception e) {

            printFailure(
                    "SQLite backup failed: "
                            + e.getMessage()
            );
        }

        System.out.println(
                "------------------------------"
        );
    }

    private static void runSQLiteRestore(
            String[] args) {

        System.out.println();
        System.out.println("Starting SQLite restore...");
        System.out.println();

        if (args.length < 2) {

            System.err.println(
                    "ERROR: Backup file path is required."
            );

            System.err.println(
                    "Example:"
            );

            System.err.println(
                    "  --sqlite-restore "
                            + "backups\\sqlite_test_backup_20260827_112309.db"
            );

            return;
        }

        Path backupFile =
                Path.of(args[1]);

        if (!validateBackupFile(backupFile)) {
            return;
        }

        try {

            SQLiteRestoreService service =
                    new SQLiteRestoreService();

            String restoreFile =
                    "sqlite-data/restored_cli_test.db";

            service.restore(
                    backupFile.toString(),
                    restoreFile
            );

            printRestoreSuccess(
                    "SQLITE",
                    backupFile,
                    restoreFile
            );

        } catch (Exception e) {

            printFailure(
                    "SQLite restore failed: "
                            + e.getMessage()
            );
        }
    }

    // =========================================================
    // COMMON BACKUP HANDLING
    // =========================================================

    private static void executeAndPrintBackup(
            BackupManager backupManager,
            DatabaseConfig config) {

        try {

            BackupResult result =
                    backupManager.executeBackup(
                            config,
                            Path.of("backups")
                    );

            System.out.println(
                    "Backup result:"
            );

            System.out.println(
                    "------------------------------"
            );

            if (result.isSuccessful()) {

                System.out.println(
                        "Status       : SUCCESS"
                );

                System.out.println(
                        "Database     : "
                                + result.getDatabaseType()
                );

                System.out.println(
                        "Backup file  : "
                                + result.getBackupFile()
                );

                System.out.println(
                        "File size    : "
                                + result.getFileSize()
                                + " bytes"
                );

                System.out.println(
                        "Completed at : "
                                + result.getCompletedAt()
                );

                System.out.println(
                        "Message      : "
                                + result.getMessage()
                );

            } else {

                System.out.println(
                        "Status       : FAILED"
                );

                System.out.println(
                        "Message      : "
                                + result.getMessage()
                );
            }

            System.out.println(
                    "------------------------------"
            );

        } catch (Exception e) {

            printFailure(
                    "Backup failed: "
                            + e.getMessage()
            );
        }
    }

    // =========================================================
    // CONFIGURATION
    // =========================================================

    private static DatabaseConfig createMySQLConfig(
            String password,
            String databaseName) {

        DatabaseConfig config =
                new DatabaseConfig();

        config.setDatabaseType("MYSQL");
        config.setHost("localhost");
        config.setPort(3306);
        config.setDatabaseName(databaseName);
        config.setUsername("root");
        config.setPassword(password);

        return config;
    }

    private static DatabaseConfig createPostgreSQLConfig(
            String password,
            String databaseName) {

        DatabaseConfig config =
                new DatabaseConfig();

        config.setDatabaseType("POSTGRESQL");
        config.setHost("localhost");
        config.setPort(5432);
        config.setDatabaseName(databaseName);
        config.setUsername("postgres");
        config.setPassword(password);

        return config;
    }

    private static DatabaseConfig createMongoDBConfig(
            String password,
            String databaseName) {

        DatabaseConfig config =
                new DatabaseConfig();

        config.setDatabaseType("MONGODB");
        config.setHost("127.0.0.1");
        config.setPort(27017);
        config.setDatabaseName(databaseName);

        // Local MongoDB server is currently configured
        // without authentication.
        // Therefore username and password are intentionally
        // left unset.
        config.setUsername(null);
        config.setPassword(null);

        return config;
    }

    // =========================================================
    // VALIDATION / OUTPUT
    // =========================================================

    private static boolean validateBackupFile(
            Path backupFile) {

        if (backupFile == null) {

            System.err.println(
                    "ERROR: Backup file cannot be null."
            );

            return false;
        }

        if (!Files.exists(backupFile)) {

            System.err.println(
                    "ERROR: Backup file does not exist:"
            );

            System.err.println(
                    "       " + backupFile
            );

            return false;
        }

        if (!Files.isRegularFile(backupFile)) {

            System.err.println(
                    "ERROR: Backup path is not a regular file:"
            );

            System.err.println(
                    "       " + backupFile
            );

            return false;
        }

        try {

            if (Files.size(backupFile) == 0) {

                System.err.println(
                        "ERROR: Backup file is empty:"
                );

                System.err.println(
                        "       " + backupFile
                );

                return false;
            }

        } catch (Exception e) {

            System.err.println(
                    "ERROR: Unable to read backup file: "
                            + e.getMessage()
            );

            return false;
        }

        return true;
    }

    private static void printRestoreSuccess(
            String database,
            Path backupFile,
            String restoreFile) {

        System.out.println(
                "Status       : SUCCESS"
        );

        System.out.println(
                "Database     : " + database
        );

        System.out.println(
                "Backup file  : " + backupFile
        );

        if (restoreFile != null) {

            System.out.println(
                    "Restore file : " + restoreFile
            );
        }

        System.out.println(
                "Message      : Database restored successfully."
        );

        System.out.println(
                "------------------------------"
        );
    }

    private static void printFailure(
            String message) {

        System.err.println(
                "Status       : FAILED"
        );

        System.err.println(
                "Message      : " + message
        );

        System.err.println(
                "------------------------------"
        );
    }
}