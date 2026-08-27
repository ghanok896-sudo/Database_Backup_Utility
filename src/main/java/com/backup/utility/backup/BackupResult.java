package com.backup.utility.backup;

import java.nio.file.Path;
import java.time.Duration;
import java.time.LocalDateTime;

public class BackupResult {

    private final boolean successful;
    private final String databaseType;
    private final Path backupFile;
    private final long fileSize;
    private final LocalDateTime startTime;
    private final LocalDateTime completedAt;
    private final long durationMillis;
    private final String message;

    public BackupResult(
            boolean successful,
            String databaseType,
            Path backupFile,
            long fileSize,
            LocalDateTime startTime,
            LocalDateTime completedAt,
            String message) {

        this.successful = successful;
        this.databaseType = databaseType;
        this.backupFile = backupFile;
        this.fileSize = fileSize;
        this.startTime = startTime;
        this.completedAt = completedAt;

        this.durationMillis = Duration.between(
                startTime,
                completedAt
        ).toMillis();

        this.message = message;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public String getDatabaseType() {
        return databaseType;
    }

    public Path getBackupFile() {
        return backupFile;
    }

    public long getFileSize() {
        return fileSize;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public long getDurationMillis() {
        return durationMillis;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "BackupResult{" +
                "successful=" + successful +
                ", databaseType='" + databaseType + '\'' +
                ", backupFile=" + backupFile +
                ", fileSize=" + fileSize +
                ", startTime=" + startTime +
                ", completedAt=" + completedAt +
                ", durationMillis=" + durationMillis +
                ", message='" + message + '\'' +
                '}';
    }
}