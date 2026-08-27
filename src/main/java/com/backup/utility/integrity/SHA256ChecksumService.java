package com.backup.utility.integrity;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;

public class SHA256ChecksumService implements ChecksumService {

    private static final int BUFFER_SIZE = 8192;

    @Override
    public String calculateSHA256(Path file) {

        validateFile(file);

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            try (InputStream input =
                         Files.newInputStream(file)) {

                byte[] buffer =
                        new byte[BUFFER_SIZE];

                int bytesRead;

                while ((bytesRead =
                        input.read(buffer)) != -1) {

                    digest.update(
                            buffer,
                            0,
                            bytesRead
                    );
                }
            }

            return HexFormat.of()
                    .formatHex(digest.digest());

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to calculate SHA-256 checksum: "
                            + e.getMessage(),
                    e
            );
        }
    }

    @Override
    public boolean verifySHA256(
            Path file,
            String expectedChecksum) {

        if (expectedChecksum == null
                || expectedChecksum.isBlank()) {

            throw new IllegalArgumentException(
                    "Expected checksum cannot be null or blank."
            );
        }

        String actualChecksum =
                calculateSHA256(file);

        return actualChecksum.equalsIgnoreCase(
                expectedChecksum.trim()
        );
    }

    private void validateFile(Path file) {

        if (file == null) {

            throw new IllegalArgumentException(
                    "File cannot be null."
            );
        }

        if (!Files.exists(file)) {

            throw new IllegalArgumentException(
                    "File does not exist: " + file
            );
        }

        if (!Files.isRegularFile(file)) {

            throw new IllegalArgumentException(
                    "Path is not a regular file: " + file
            );
        }
    }
}