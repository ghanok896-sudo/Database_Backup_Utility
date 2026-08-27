package com.backup.utility.compression;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.zip.GZIPOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class BackupCompressor implements CompressionService {

    private static final int BUFFER_SIZE = 8192;

    @Override
    public Path compress(Path source) {
        return compress(source, "zip");
    }

    @Override
    public Path compress(
            Path source,
            String format) {

        validateSource(source);

        if (format == null || format.isBlank()) {
            throw new IllegalArgumentException(
                    "Compression format is required."
            );
        }

        String normalizedFormat =
                format.trim().toLowerCase();

        return switch (normalizedFormat) {
            case "zip" -> compressZip(source);
            case "gzip", "gz" -> compressGzip(source);
            default -> throw new IllegalArgumentException(
                    "Unsupported compression format: "
                            + format
                            + ". Supported formats: ZIP, GZIP."
            );
        };
    }

    private Path compressZip(Path source) {

        Path output;

        if (Files.isDirectory(source)) {

            output = Path.of(
                    source.toString() + ".zip"
            );

        } else {

            output = Path.of(
                    source.toString() + ".zip"
            );
        }

        try {

            Files.createDirectories(
                    output.toAbsolutePath()
                            .getParent()
            );

            try (OutputStream fileOutput =
                         Files.newOutputStream(
                                 output,
                                 StandardOpenOption.CREATE,
                                 StandardOpenOption.TRUNCATE_EXISTING
                         );

                 BufferedOutputStream bufferedOutput =
                         new BufferedOutputStream(
                                 fileOutput
                         );

                 ZipOutputStream zipOutput =
                         new ZipOutputStream(
                                 bufferedOutput
                         )) {

                if (Files.isDirectory(source)) {

                    Path root =
                            source.toAbsolutePath();

                    try (var paths =
                                 Files.walk(root)) {

                        paths.filter(
                                        Files::isRegularFile
                                )
                                .forEach(file -> {

                                    try {

                                        String entryName =
                                                root.relativize(
                                                                file.toAbsolutePath()
                                                        )
                                                        .toString()
                                                        .replace(
                                                                '\\',
                                                                '/'
                                                        );

                                        ZipEntry entry =
                                                new ZipEntry(
                                                        entryName
                                                );

                                        zipOutput.putNextEntry(
                                                entry
                                        );

                                        copy(
                                                file,
                                                zipOutput
                                        );

                                        zipOutput.closeEntry();

                                    } catch (IOException e) {

                                        throw new CompressionException(
                                                "Failed to add file to ZIP: "
                                                        + file,
                                                e
                                        );
                                    }
                                });
                    }

                } else {

                    ZipEntry entry =
                            new ZipEntry(
                                    source.getFileName()
                                            .toString()
                            );

                    zipOutput.putNextEntry(entry);

                    copy(
                            source,
                            zipOutput
                    );

                    zipOutput.closeEntry();
                }
            }

            return output;

        } catch (CompressionException e) {

            deleteIfExists(output);
            throw e;

        } catch (IOException e) {

            deleteIfExists(output);

            throw new CompressionException(
                    "ZIP compression failed: "
                            + e.getMessage(),
                    e
            );
        }
    }

    private Path compressGzip(Path source) {

        if (Files.isDirectory(source)) {

            throw new IllegalArgumentException(
                    "GZIP compression supports files only. "
                            + "Use ZIP for backup directories."
            );
        }

        Path output =
                Path.of(
                        source.toString() + ".gz"
                );

        try {

            Files.createDirectories(
                    output.toAbsolutePath()
                            .getParent()
            );

            try (InputStream fileInput =
                         Files.newInputStream(source);

                 BufferedInputStream bufferedInput =
                         new BufferedInputStream(
                                 fileInput
                         );

                 OutputStream fileOutput =
                         Files.newOutputStream(
                                 output,
                                 StandardOpenOption.CREATE,
                                 StandardOpenOption.TRUNCATE_EXISTING
                         );

                 BufferedOutputStream bufferedOutput =
                         new BufferedOutputStream(
                                 fileOutput
                         );

                 GZIPOutputStream gzipOutput =
                         new GZIPOutputStream(
                                 bufferedOutput
                         )) {

                byte[] buffer =
                        new byte[BUFFER_SIZE];

                int bytesRead;

                while ((bytesRead =
                        bufferedInput.read(buffer)) != -1) {

                    gzipOutput.write(
                            buffer,
                            0,
                            bytesRead
                    );
                }
            }

            return output;

        } catch (IOException e) {

            deleteIfExists(output);

            throw new CompressionException(
                    "GZIP compression failed: "
                            + e.getMessage(),
                    e
            );
        }
    }

    private void copy(
            Path source,
            OutputStream output)
            throws IOException {

        try (InputStream input =
                     new BufferedInputStream(
                             Files.newInputStream(source)
                     )) {

            byte[] buffer =
                    new byte[BUFFER_SIZE];

            int bytesRead;

            while ((bytesRead =
                    input.read(buffer)) != -1) {

                output.write(
                        buffer,
                        0,
                        bytesRead
                );
            }
        }
    }

    private void validateSource(
            Path source) {

        if (source == null) {

            throw new IllegalArgumentException(
                    "Source backup cannot be null."
            );
        }

        if (!Files.exists(source)) {

            throw new IllegalArgumentException(
                    "Source backup does not exist: "
                            + source
            );
        }
    }

    private void deleteIfExists(
            Path path) {

        try {

            Files.deleteIfExists(path);

        } catch (IOException ignored) {
            // Cleanup failure should not hide
            // the original compression error.
        }
    }

    private static class CompressionException
            extends RuntimeException {

        public CompressionException(
                String message,
                Throwable cause) {

            super(message, cause);
        }
    }
}