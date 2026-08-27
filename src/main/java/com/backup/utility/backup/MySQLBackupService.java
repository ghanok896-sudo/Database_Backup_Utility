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

public class MySQLBackupService implements BackupService {

    private static final DateTimeFormatter FILE_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private final String mysqldumpPath;

    public MySQLBackupService() {
        this("mysqldump");
    }

    public MySQLBackupService(String mysqldumpPath) {
        this.mysqldumpPath = mysqldumpPath;
    }

    @Override
    public Path backup(DatabaseConfig config, Path outputDirectory) {

        validateConfig(config);

        try {
            Files.createDirectories(outputDirectory);

            String timestamp =
                    LocalDateTime.now().format(FILE_DATE_FORMAT);

            Path backupFile = outputDirectory.resolve(
                    config.getDatabaseName()
                            + "_backup_"
                            + timestamp
                            + ".sql"
            );

            List<String> command = new ArrayList<>();

            command.add(mysqldumpPath);
            command.add("--host=" + config.getHost());
            command.add("--port=" + config.getPort());
            command.add("--user=" + config.getUsername());

            command.add("--result-file=" + backupFile.toAbsolutePath());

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

            processBuilder.redirectErrorStream(false);

            Process process = processBuilder.start();

            String errorOutput;

            try (BufferedReader errorReader =
                         new BufferedReader(
                                 new InputStreamReader(
                                         process.getErrorStream()))) {

                errorOutput = errorReader.lines()
                        .reduce("", (a, b) -> a + System.lineSeparator() + b);
            }

            int exitCode = process.waitFor();

            if (exitCode != 0) {

                Files.deleteIfExists(backupFile);

                throw new RuntimeException(
                        "MySQL backup failed. Exit code: "
                                + exitCode
                                + ". Error: "
                                + errorOutput
                );
            }

            if (!Files.exists(backupFile)
                    || Files.size(backupFile) == 0) {

                throw new RuntimeException(
                        "MySQL backup completed but the backup file is empty."
                );
            }

            return backupFile;

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to execute mysqldump: "
                            + e.getMessage(),
                    e
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "MySQL backup process was interrupted.",
                    e
            );
        }
    }

    @Override
    public String getDatabaseType() {
        return "MYSQL";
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
}