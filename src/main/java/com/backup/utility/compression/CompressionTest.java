package com.backup.utility.compression;

import java.nio.file.Files;
import java.nio.file.Path;

public class CompressionTest {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("     Compression Test");
        System.out.println("==========================================");

        try {

            Path testDirectory =
                    Path.of("compression-test");

            Files.createDirectories(testDirectory);

            Path testFile =
                    testDirectory.resolve("test-backup.sql");

            String content =
                    """
                    -- Database Backup Utility Test
                    CREATE TABLE users (
                        id INT PRIMARY KEY,
                        username VARCHAR(100)
                    );

                    INSERT INTO users VALUES
                    (1, 'admin'),
                    (2, 'testuser');
                    """;

            Files.writeString(
                    testFile,
                    content
            );

            System.out.println();
            System.out.println(
                    "Source file : " + testFile
            );

            System.out.println(
                    "Source size : "
                            + Files.size(testFile)
                            + " bytes"
            );

            BackupCompressor compressor =
                    new BackupCompressor();

            // ZIP test
            System.out.println();
            System.out.println("Testing ZIP compression...");

            Path zipFile =
                    compressor.compress(
                            testFile,
                            "zip"
                    );

            System.out.println(
                    "ZIP file    : " + zipFile
            );

            System.out.println(
                    "ZIP size    : "
                            + Files.size(zipFile)
                            + " bytes"
            );

            // GZIP test
            System.out.println();
            System.out.println("Testing GZIP compression...");

            Path gzipFile =
                    compressor.compress(
                            testFile,
                            "gzip"
                    );

            System.out.println(
                    "GZIP file   : " + gzipFile
            );

            System.out.println(
                    "GZIP size   : "
                            + Files.size(gzipFile)
                            + " bytes"
            );

            // Verification
            System.out.println();
            System.out.println("Verification:");
            System.out.println("------------------------------");

            System.out.println(
                    "Source exists : "
                            + Files.exists(testFile)
            );

            System.out.println(
                    "ZIP exists    : "
                            + Files.exists(zipFile)
            );

            System.out.println(
                    "GZIP exists   : "
                            + Files.exists(gzipFile)
            );

            if (Files.exists(zipFile)
                    && Files.size(zipFile) > 0
                    && Files.exists(gzipFile)
                    && Files.size(gzipFile) > 0) {

                System.out.println();
                System.out.println(
                        "COMPRESSION TEST PASSED"
                );

            } else {

                System.out.println();
                System.out.println(
                        "COMPRESSION TEST FAILED"
                );
            }

            System.out.println(
                    "------------------------------"
            );

        } catch (Exception e) {

            System.err.println();
            System.err.println(
                    "COMPRESSION TEST FAILED"
            );

            System.err.println(
                    "Error: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}