package com.backup.utility.storage.cloud;

import java.nio.file.Path;

public interface CloudStorageService {

    String upload(Path file);

}