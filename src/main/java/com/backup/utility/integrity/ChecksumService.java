package com.backup.utility.integrity;

import java.nio.file.Path;

public interface ChecksumService {

    String calculateSHA256(Path file);

    boolean verifySHA256(Path file, String expectedChecksum);
}