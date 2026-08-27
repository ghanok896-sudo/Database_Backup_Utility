package com.backup.utility.storage;

import java.nio.file.Path;

/**
 * Interface for cloud/local backup storage operations.
 */
public interface StorageService {

    /**
     * Uploads a backup file or backup directory to storage.
     *
     * @param source backup file or directory
     * @return number of uploaded objects
     */
    int upload(Path source);

    /**
     * Returns the storage type.
     *
     * @return storage type
     */
    String getStorageType();
}