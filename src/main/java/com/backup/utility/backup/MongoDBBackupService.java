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
import java.util.concurrent.TimeUnit;

public class MongoDBBackupService implements BackupService {

    private static final DateTimeFormatter FILE_DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private static final long PROCESS_TIMEOUT_MINUTES = 5;

    private final String mongodumpPath;

    public MongoDBBackupService() {
        this("mongodump");
    }

    public MongoDBBackupService(String mongodumpPath) {

        if (mongodumpPath == null || mongodumpPath.isBlank()) {
            throw new IllegalArgumentException(
                    "mongodump path cannot be null or blank."
            );
        }

        this.mongodumpPath = mongodumpPath;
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

        Path backupDirectory = null;

        try {

            Files.createDirectories(outputDirectory);

            String timestamp =
                    LocalDateTime.now()
                            .format(FILE_DATE_FORMAT);

            backupDirectory =
                    outputDirectory.resolve(
                            config.getDatabaseName()
                                    + "_backup_"
                                    + timestamp
                    );

            /*
             * IMPORTANT:
             * Do NOT create backupDirectory here.
             *
             * mongodump will create the directory itself.
             */

            List<String> command = new ArrayList<>();

            command.add(mongodumpPath);

            /*
             * Use connection string when provided.
             */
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

                /*
                 * Add authentication only when configured.
                 */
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

            /*
             * Backup only the configured MongoDB database.
             */
            command.add(
                    "--db="
                            + config.getDatabaseName()
            );

            /*
             * mongodump creates this directory.
             */
            command.add(
                    "--out="
                            + backupDirectory.toAbsolutePath()
            );

            System.out.println(
                    "Executing MongoDB backup command..."
            );

            ProcessBuilder processBuilder =
                    new ProcessBuilder(command);

            /*
             * Combine stdout and stderr.
             */
            processBuilder.redirectErrorStream(true);

            Process process =
                    processBuilder.start();

            String processOutput;

            try (BufferedReader reader =
                         new BufferedReader(
                                 new InputStreamReader(
                                         process.getInputStream()))) {

                StringBuilder output =
                        new StringBuilder();

                String line;

                while ((line = reader.readLine()) != null) {

                    output.append(line)
                            .append(System.lineSeparator());

                    System.out.println(line);
                }

                processOutput = output.toString();
            }

            /*
             * Wait for mongodump to finish.
             */
            boolean completed =
                    process.waitFor(
                            PROCESS_TIMEOUT_MINUTES,
                            TimeUnit.MINUTES
                    );

            if (!completed) {

                process.destroyForcibly();

                deleteDirectory(backupDirectory);

                throw new RuntimeException(
                        "MongoDB backup timed out after "
                                + PROCESS_TIMEOUT_MINUTES
                                + " minutes."
                );
            }

            int exitCode =
                    process.exitValue();

            if (exitCode != 0) {

                deleteDirectory(backupDirectory);

                throw new RuntimeException(
                        "MongoDB backup failed. "
                                + "Exit code: "
                                + exitCode
                                + ". Error: "
                                + processOutput.trim()
                );
            }

            /*
             * Verify that mongodump actually created files.
             */
            if (!Files.exists(backupDirectory)
                    || isDirectoryEmpty(backupDirectory)) {

                deleteDirectory(backupDirectory);

                throw new RuntimeException(
                        "MongoDB backup completed but "
                                + "the backup directory is empty."
                );
            }

            System.out.println(
                    "MongoDB backup created successfully."
            );

            return backupDirectory;

        } catch (IOException e) {

            if (backupDirectory != null) {
                try {
                    deleteDirectory(backupDirectory);
                } catch (IOException ignored) {
                    // Ignore cleanup failure.
                }
            }

            throw new RuntimeException(
                    "Unable to execute mongodump: "
                            + e.getMessage(),
                    e
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            if (backupDirectory != null) {
                try {
                    deleteDirectory(backupDirectory);
                } catch (IOException ignored) {
                    // Ignore cleanup failure.
                }
            }

            throw new RuntimeException(
                    "MongoDB backup process was interrupted.",
                    e
            );
        }
    }

    @Override
    public String getDatabaseType() {
        return "MONGODB";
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

    private boolean isDirectoryEmpty(
            Path directory)
            throws IOException {

        try (var files = Files.walk(directory)) {

            return files.noneMatch(
                    Files::isRegularFile
            );
        }
    }

    private void deleteDirectory(
            Path directory)
            throws IOException {

        if (!Files.exists(directory)) {
            return;
        }

        try (var paths = Files.walk(directory)) {

            paths.sorted(
                            (a, b) ->
                                    b.compareTo(a)
                    )
                    .forEach(path -> {

                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException e) {
                            // Ignore cleanup failure.
                        }
                    });
        }
    }
}