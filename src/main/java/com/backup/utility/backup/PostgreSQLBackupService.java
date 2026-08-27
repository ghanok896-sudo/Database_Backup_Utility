package com.backup.utility.backup;

import com.backup.utility.config.DatabaseConfig;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PostgreSQLBackupService implements BackupService {

    private static final DateTimeFormatter FILE_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private final String pgDumpPath;

    public PostgreSQLBackupService() {
        this("pg_dump");
    }

    public PostgreSQLBackupService(String pgDumpPath) {
        if (pgDumpPath == null || pgDumpPath.isBlank()) {
            throw new IllegalArgumentException(
                    "pg_dump path cannot be null or blank."
            );
        }

        this.pgDumpPath = pgDumpPath;
    }

    @Override
    public Path backup(
            DatabaseConfig config,
            Path outputDirectory) {

        validateConfig(config);

        if (outputDirectory == null) {
            throw new IllegalArgumentException(
                    "Output directory cannot be null."
            );
        }

        try {
            Files.createDirectories(outputDirectory);

            String timestamp =
                    LocalDateTime.now()
                            .format(FILE_DATE_FORMAT);

            Path backupFile =
                    outputDirectory.resolve(
                            config.getDatabaseName()
                                    + "_backup_"
                                    + timestamp
                                    + ".sql"
                    );

            List<String> command =
                    new ArrayList<>();

            command.add(pgDumpPath);
            command.add("--host=" + config.getHost());
            command.add("--port=" + config.getPort());
            command.add("--username=" + config.getUsername());
            command.add("--format=plain");
            command.add("--file=" + backupFile.toAbsolutePath());
            command.add(config.getDatabaseName());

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

            Process process =
                    processBuilder.start();

            String errorOutput;

            try (BufferedReader errorReader =
                         new BufferedReader(
                                 new InputStreamReader(
                                         process.getErrorStream()))) {

                errorOutput = errorReader.lines()
                        .reduce(
                                "",
                                (a, b) ->
                                        a + System.lineSeparator() + b
                        );
            }

            int exitCode =
                    process.waitFor();

            if (exitCode != 0) {

                Files.deleteIfExists(backupFile);

                throw new RuntimeException(
                        "PostgreSQL backup failed. "
                                + "Exit code: "
                                + exitCode
                                + ". Error: "
                                + errorOutput.trim()
                );
            }

            if (!Files.exists(backupFile)
                    || Files.size(backupFile) == 0) {

                throw new RuntimeException(
                        "PostgreSQL backup completed "
                                + "but the backup file is empty."
                );
            }

            return backupFile;

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to execute pg_dump: "
                            + e.getMessage(),
                    e
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "PostgreSQL backup process was interrupted.",
                    e
            );
        }
    }

    @Override
    public String getDatabaseType() {
        return "POSTGRESQL";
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
}