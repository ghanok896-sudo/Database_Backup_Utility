package com.backup.utility.compression;

import java.nio.file.Path;

public interface CompressionService {

    Path compress(Path source);

    Path compress(Path source, String format);

}