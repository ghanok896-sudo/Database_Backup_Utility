package com.backup.utility.restore;

import com.backup.utility.config.DatabaseConfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PostgreSQLRestoreService {

    private final String psqlPath;

    public PostgreSQLRestoreService() {
        this("psql");
    }

    public PostgreSQLRestoreService(String psqlPath) {
        if (psqlPath == null || psqlPath.isBlank()) {
            throw new IllegalArgumentException(
                    "psql path cannot be null or blank."
            );
        }

        this.psqlPath = psqlPath;
    }

    public void restore(
            DatabaseConfig config,
            Path backupFile) {

        validateConfig(config);
        validateBackupFile(backupFile);

        List<String> command =
                new ArrayList<>();

        command.add(psqlPath);
        command.add("--host=" + config.getHost());
        command.add("--port=" + config.getPort());
        command.add("--username=" + config.getUsername());
        command.add("--dbname=" + config.getDatabaseName());
        command.add("--file=" + backupFile.toAbsolutePath());

        ProcessBuilder processBuilder =
                new ProcessBuilder(command);

        if (config.getPassword() != null
                && !config.getPassword().isBlank()) {

            processBuilder.environment().put(
                    "PGPASSWORD",
                    config.getPassword()
            );
        }

        processBuilder.redirectErrorStream(false);

        try {

            Process process =
                    processBuilder.start();

            String errorOutput;

            try (var errorStream =
                         process.getErrorStream()) {

                errorOutput =
                        new String(
                                errorStream.readAllBytes()
                        );
            }

            int exitCode =
                    process.waitFor();

            if (exitCode != 0) {

                throw new RuntimeException(
                        "PostgreSQL restore failed. "
                                + "Exit code: "
                                + exitCode
                                + ". Error: "
                                + errorOutput.trim()
                );
            }

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to execute psql: "
                            + e.getMessage(),
                    e
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "PostgreSQL restore process was interrupted.",
                    e
            );
        }
    }

    private void validateConfig(
            DatabaseConfig config) {

        if (config == null) {
            throw new IllegalArgumentException(
                    "Database configuration cannot be null."
            );
        }

        if (config.getHost() == null
                || config.getHost().isBlank()) {

            throw new IllegalArgumentException(
                    "PostgreSQL host is required."
            );
        }

        if (config.getPort() <= 0) {

            throw new IllegalArgumentException(
                    "PostgreSQL port must be greater than zero."
            );
        }

        if (config.getDatabaseName() == null
                || config.getDatabaseName().isBlank()) {

            throw new IllegalArgumentException(
                    "PostgreSQL database name is required."
            );
        }

        if (config.getUsername() == null
                || config.getUsername().isBlank()) {

            throw new IllegalArgumentException(
                    "PostgreSQL username is required."
            );
        }
    }

    private void validateBackupFile(
            Path backupFile) {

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

        } catch (IOException e) {

            throw new IllegalArgumentException(
                    "Unable to read backup file: "
                            + backupFile,
                    e
            );
        }
    }
}