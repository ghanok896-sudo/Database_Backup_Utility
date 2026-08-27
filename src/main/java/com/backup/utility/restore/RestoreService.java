package com.backup.utility.restore;

import com.backup.utility.config.DatabaseConfig;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class RestoreService {

    private final String mysqlPath;

    public RestoreService() {
        this("mysql");
    }

    public RestoreService(String mysqlPath) {
        this.mysqlPath = mysqlPath;
    }

    public void restore(
            DatabaseConfig config,
            Path backupFile) {

        validateConfig(config);
        validateBackupFile(backupFile);

        List<String> command = new ArrayList<>();

        command.add(mysqlPath);
        command.add("--host=" + config.getHost());
        command.add("--port=" + config.getPort());
        command.add("--user=" + config.getUsername());
        command.add(config.getDatabaseName());

        ProcessBuilder processBuilder =
                new ProcessBuilder(command);

        if (config.getPassword() != null
                && !config.getPassword().isBlank()) {

            processBuilder.environment().put(
                    "MYSQL_PWD",
                    config.getPassword()
            );
        }

        processBuilder.redirectInput(
                backupFile.toFile()
        );

        processBuilder.redirectErrorStream(false);

        try {

            Process process = processBuilder.start();

            String errorOutput = new String(
                    process.getErrorStream().readAllBytes()
            );

            int exitCode = process.waitFor();

            if (exitCode != 0) {

                throw new RuntimeException(
                        "MySQL restore failed. Exit code: "
                                + exitCode
                                + ". Error: "
                                + errorOutput
                );
            }

        } catch (Exception e) {

            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

            throw new RuntimeException(
                    "Unable to restore MySQL backup: "
                            + e.getMessage(),
                    e
            );
        }
    }

    private void validateConfig(DatabaseConfig config) {

        if (config == null) {
            throw new IllegalArgumentException(
                    "Database configuration cannot be null."
            );
        }

        if (config.getHost() == null
                || config.getHost().isBlank()) {

            throw new IllegalArgumentException(
                    "MySQL host is required."
            );
        }

        if (config.getPort() <= 0) {

            throw new IllegalArgumentException(
                    "MySQL port must be greater than zero."
            );
        }

        if (config.getDatabaseName() == null
                || config.getDatabaseName().isBlank()) {

            throw new IllegalArgumentException(
                    "MySQL database name is required."
            );
        }

        if (config.getUsername() == null
                || config.getUsername().isBlank()) {

            throw new IllegalArgumentException(
                    "MySQL username is required."
            );
        }
    }

    private void validateBackupFile(Path backupFile) {

        if (backupFile == null) {

            throw new IllegalArgumentException(
                    "Backup file cannot be null."
            );
        }

        if (!Files.exists(backupFile)) {

            throw new IllegalArgumentException(
                    "Backup file does not exist: "
                            + backupFile
            );
        }

        if (!Files.isRegularFile(backupFile)) {

            throw new IllegalArgumentException(
                    "Backup path is not a file: "
                            + backupFile
            );
        }

        try {

            if (Files.size(backupFile) == 0) {

                throw new IllegalArgumentException(
                        "Backup file is empty: "
                                + backupFile
                );
            }

        } catch (Exception e) {

            throw new IllegalArgumentException(
                    "Unable to read backup file: "
                            + backupFile,
                    e
            );
        }
    }
}