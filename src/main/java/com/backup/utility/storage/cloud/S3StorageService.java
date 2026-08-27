package com.backup.utility.storage.cloud;

import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

import java.nio.file.Files;
import java.nio.file.Path;

public class S3StorageService implements CloudStorageService {

    private final S3Client s3Client;
    private final String bucketName;
    private final String keyPrefix;

    public S3StorageService(
            String bucketName,
            String region) {

        this(
                bucketName,
                region,
                "database-backups"
        );
    }

    public S3StorageService(
            String bucketName,
            String region,
            String keyPrefix) {

        if (bucketName == null
                || bucketName.isBlank()) {

            throw new IllegalArgumentException(
                    "S3 bucket name cannot be null or blank."
            );
        }

        if (region == null
                || region.isBlank()) {

            throw new IllegalArgumentException(
                    "AWS region cannot be null or blank."
            );
        }

        if (keyPrefix == null) {
            keyPrefix = "";
        }

        this.bucketName = bucketName.trim();

        this.keyPrefix =
                normalizePrefix(keyPrefix);

        try {

            this.s3Client =
                    S3Client.builder()
                            .region(
                                    Region.of(
                                            region.trim()
                                    )
                            )
                            .build();

        } catch (Exception e) {

            throw new IllegalArgumentException(
                    "Unable to create AWS S3 client: "
                            + e.getMessage(),
                    e
            );
        }
    }

    @Override
    public String upload(Path file) {

        validateFile(file);

        String fileName =
                file.getFileName().toString();

        String key;

        if (keyPrefix.isBlank()) {

            key = fileName;

        } else {

            key =
                    keyPrefix
                            + "/"
                            + fileName;
        }

        try {

            PutObjectRequest request =
                    PutObjectRequest.builder()
                            .bucket(bucketName)
                            .key(key)
                            .build();

            s3Client.putObject(
                    request,
                    RequestBody.fromFile(file)
            );

            return "s3://"
                    + bucketName
                    + "/"
                    + key;

        } catch (S3Exception e) {

            throw new RuntimeException(
                    "S3 upload failed: "
                            + e.awsErrorDetails()
                            .errorMessage(),
                    e
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "S3 upload failed: "
                            + e.getMessage(),
                    e
            );
        }
    }

    private void validateFile(Path file) {

        if (file == null) {

            throw new IllegalArgumentException(
                    "Backup file cannot be null."
            );
        }

        if (!Files.exists(file)) {

            throw new IllegalArgumentException(
                    "Backup file does not exist: "
                            + file
            );
        }

        if (!Files.isRegularFile(file)) {

            throw new IllegalArgumentException(
                    "Backup path is not a regular file: "
                            + file
            );
        }

        try {

            if (Files.size(file) == 0) {

                throw new IllegalArgumentException(
                        "Backup file is empty: "
                                + file
                );
            }

        } catch (java.io.IOException e) {

            throw new IllegalArgumentException(
                    "Unable to read backup file: "
                            + file,
                    e
            );
        }
    }

    private String normalizePrefix(
            String prefix) {

        String normalized =
                prefix.trim();

        while (normalized.startsWith("/")) {

            normalized =
                    normalized.substring(1);
        }

        while (normalized.endsWith("/")) {

            normalized =
                    normalized.substring(
                            0,
                            normalized.length() - 1
                    );
        }

        return normalized;
    }

    public void close() {

        if (s3Client != null) {

            s3Client.close();
        }
    }
}