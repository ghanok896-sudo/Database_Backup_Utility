package com.backup.utility.backup;

import com.backup.utility.config.DatabaseConfig;

import java.nio.file.Path;

public interface BackupService {

    Path backup(DatabaseConfig config, Path outputDirectory);

    String getDatabaseType();
}