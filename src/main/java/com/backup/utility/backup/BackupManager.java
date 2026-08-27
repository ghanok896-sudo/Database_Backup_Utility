package com.backup.utility.backup;

import com.backup.utility.config.DatabaseConfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

public class BackupManager {

    private final BackupService backupService;

    public BackupManager(BackupService backupService) {

        if (backupService == null) {
            throw new IllegalArgumentException(
                    "Backup service cannot be null."
            );
        }

        this.backupService = backupService;
    }

    public BackupResult executeBackup(
            DatabaseConfig config,
            Path outputDirectory) {

        LocalDateTime startTime = LocalDateTime.now();

        try {

            Path backupFile =
                    backupService.backup(
                            config,
                            outputDirectory
                    );

            if (backupFile == null) {
                throw new IllegalStateException(
                        "Backup service returned a null backup file."
                );
            }

            if (!Files.exists(backupFile)) {
                throw new IllegalStateException(
                        "Backup file was not created: "
                                + backupFile
                );
            }

            long fileSize = calculateBackupSize(backupFile);

            LocalDateTime completedAt =
                    LocalDateTime.now();

            return new BackupResult(
                    true,
                    backupService.getDatabaseType(),
                    backupFile,
                    fileSize,
                    startTime,
                    completedAt,
                    "Backup completed successfully."
            );

        } catch (Exception e) {

            LocalDateTime completedAt =
                    LocalDateTime.now();

            String errorMessage =
                    e.getMessage();

            if (errorMessage == null
                    || errorMessage.isBlank()) {

                errorMessage =
                        e.getClass().getSimpleName();
            }

            return new BackupResult(
                    false,
                    backupService.getDatabaseType(),
                    null,
                    0,
                    startTime,
                    completedAt,
                    "Backup failed: " + errorMessage
            );
        }
    }

    private long calculateBackupSize(Path backupPath)
            throws IOException {

        if (Files.isRegularFile(backupPath)) {
            return Files.size(backupPath);
        }

        if (Files.isDirectory(backupPath)) {

            try (var paths = Files.walk(backupPath)) {

                return paths
                        .filter(Files::isRegularFile)
                        .mapToLong(path -> {

                            try {
                                return Files.size(path);
                            } catch (IOException e) {
                                throw new RuntimeException(
                                        "Unable to determine file size: "
                                                + path,
                                        e
                                );
                            }

                        })
                        .sum();
            }
        }

        throw new IOException(
                "Backup path is neither a file nor a directory: "
                        + backupPath
        );
    }
}