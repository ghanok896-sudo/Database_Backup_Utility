package com.backup.utility.restore;

import com.backup.utility.config.DatabaseConfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MongoDBRestoreService {

    private final String mongorestorePath;

    public MongoDBRestoreService() {
        this("mongorestore");
    }

    public MongoDBRestoreService(String mongorestorePath) {
        if (mongorestorePath == null || mongorestorePath.isBlank()) {
            throw new IllegalArgumentException(
                    "mongorestore path cannot be null or blank."
            );
        }

        this.mongorestorePath = mongorestorePath;
    }

    public void restore(
            DatabaseConfig config,
            Path backupDirectory) {

        validateConfig(config);
        validateBackupDirectory(backupDirectory);

        List<String> command =
                new ArrayList<>();

        command.add(mongorestorePath);

        if (config.getConnectionString() != null
                && !config.getConnectionString().isBlank()) {

            command.add(
                    "--uri="
                            + config.getConnectionString()
            );

        } else {

            command.add(
                    "--host="
                            + config.getHost()
                            + ":"
                            + config.getPort()
            );

            if (config.getUsername() != null
                    && !config.getUsername().isBlank()) {

                command.add(
                        "--username="
                                + config.getUsername()
                );
            }

            if (config.getPassword() != null
                    && !config.getPassword().isBlank()) {

                command.add(
                        "--password="
                                + config.getPassword()
                );
            }
        }

        command.add(
                "--db="
                        + config.getDatabaseName()
        );

        command.add(
                backupDirectory.toAbsolutePath().toString()
        );

        ProcessBuilder processBuilder =
                new ProcessBuilder(command);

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
                        "MongoDB restore failed. "
                                + "Exit code: "
                                + exitCode
                                + ". Error: "
                                + errorOutput.trim()
                );
            }

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to execute mongorestore: "
                            + e.getMessage(),
                    e
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "MongoDB restore process was interrupted.",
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

        if (config.getDatabaseName() == null
                || config.getDatabaseName().isBlank()) {

            throw new IllegalArgumentException(
                    "MongoDB database name is required."
            );
        }

        if (config.getConnectionString() == null
                || config.getConnectionString().isBlank()) {

            if (config.getHost() == null
                    || config.getHost().isBlank()) {

                throw new IllegalArgumentException(
                        "MongoDB host is required."
                );
            }

            if (config.getPort() <= 0) {

                throw new IllegalArgumentException(
                        "MongoDB port must be greater than zero."
                );
            }
        }
    }

    private void validateBackupDirectory(
            Path backupDirectory) {

        if (backupDirectory == null) {

            throw new IllegalArgumentException(
                    "Backup directory cannot be null."
            );
        }

        if (!Files.exists(backupDirectory)) {

            throw new IllegalArgumentException(
                    "Backup directory does not exist: "
                            + backupDirectory
            );
        }

        if (!Files.isDirectory(backupDirectory)) {

            throw new IllegalArgumentException(
                    "Backup path is not a directory: "
                            + backupDirectory
            );
        }

        try {

            if (Files.list(backupDirectory).findAny().isEmpty()) {

                throw new IllegalArgumentException(
                        "Backup directory is empty: "
                                + backupDirectory
                );
            }

        } catch (IOException e) {

            throw new IllegalArgumentException(
                    "Unable to read backup directory: "
                            + backupDirectory,
                    e
            );
        }
    }
}