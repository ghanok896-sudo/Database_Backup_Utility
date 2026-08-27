package com.backup.utility.integrity;

import java.nio.file.Files;
import java.nio.file.Path;

public class ChecksumTest {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("     SHA-256 Checksum Test");
        System.out.println("==========================================");

        try {

            Path testFile =
                    Path.of("checksum-test.txt");

            Files.writeString(
                    testFile,
                    "Database Backup Utility - SHA-256 Test"
            );

            SHA256ChecksumService service =
                    new SHA256ChecksumService();

            System.out.println();
            System.out.println(
                    "Test file : " + testFile
            );

            System.out.println(
                    "File size : "
                            + Files.size(testFile)
                            + " bytes"
            );

            String checksum =
                    service.calculateSHA256(testFile);

            System.out.println();
            System.out.println(
                    "SHA-256   : " + checksum
            );

            boolean valid =
                    service.verifySHA256(
                            testFile,
                            checksum
                    );

            System.out.println();
            System.out.println(
                    "Verification with correct checksum : "
                            + valid
            );

            boolean invalid =
                    service.verifySHA256(
                            testFile,
                            "0000000000000000000000000000000000000000000000000000000000000000"
                    );

            System.out.println(
                    "Verification with wrong checksum   : "
                            + invalid
            );

            if (valid && !invalid) {

                System.out.println();
                System.out.println(
                        "CHECKSUM TEST PASSED"
                );

            } else {

                System.out.println();
                System.out.println(
                        "CHECKSUM TEST FAILED"
                );
            }

            System.out.println(
                    "------------------------------------------"
            );

        } catch (Exception e) {

            System.err.println();
            System.err.println(
                    "CHECKSUM TEST FAILED"
            );

            System.err.println(
                    "Error: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}