package com.backup.utility.storage.cloud;

import java.nio.file.Files;
import java.nio.file.Path;

public class S3StorageTest {

    public static void main(String[] args) {

        System.out.println(
                "=========================================="
        );

        System.out.println(
                "     AWS S3 Cloud Storage Test"
        );

        System.out.println(
                "=========================================="
        );

        String bucket =
                System.getenv(
                        "BACKUP_S3_BUCKET"
                );

        String region =
                System.getenv(
                        "BACKUP_AWS_REGION"
                );

        if (bucket == null
                || bucket.isBlank()) {

            System.err.println();
            System.err.println(
                    "ERROR: BACKUP_S3_BUCKET "
                            + "environment variable is not set."
            );

            return;
        }

        if (region == null
                || region.isBlank()) {

            System.err.println();
            System.err.println(
                    "ERROR: BACKUP_AWS_REGION "
                            + "environment variable is not set."
            );

            return;
        }

        Path testDirectory =
                Path.of("cloud-test");

        Path testFile =
                testDirectory.resolve(
                        "cloud-test-backup.sql"
                );

        try {

            Files.createDirectories(
                    testDirectory
            );

            String content =
                    """
                    -- Database Backup Utility
                    -- AWS S3 Cloud Storage Test

                    CREATE TABLE cloud_test (
                        id INT PRIMARY KEY,
                        name VARCHAR(100)
                    );

                    INSERT INTO cloud_test
                    VALUES
                    (1, 'S3 Test');
                    """;

            Files.writeString(
                    testFile,
                    content
            );

            System.out.println();
            System.out.println(
                    "Test file : " + testFile
            );

            System.out.println(
                    "File size : "
                            + Files.size(testFile)
                            + " bytes"
            );

            System.out.println(
                    "S3 bucket : " + bucket
            );

            System.out.println(
                    "AWS region: " + region
            );

            System.out.println();
            System.out.println(
                    "Uploading backup to AWS S3..."
            );

            S3StorageService storage =
                    new S3StorageService(
                            bucket,
                            region
                    );

            try {

                String location =
                        storage.upload(testFile);

                System.out.println();
                System.out.println(
                        "Upload completed successfully."
                );

                System.out.println(
                        "S3 location: "
                                + location
                );

                System.out.println();
                System.out.println(
                        "CLOUD STORAGE TEST PASSED"
                );

            } finally {

                storage.close();
            }

            System.out.println(
                    "------------------------------------------"
            );

        } catch (Exception e) {

            System.err.println();
            System.err.println(
                    "CLOUD STORAGE TEST FAILED"
            );

            System.err.println(
                    "Error: "
                            + e.getMessage()
            );

            e.printStackTrace();

            System.out.println(
                    "------------------------------------------"
            );
        }
    }
}