package dev.isxander.steam.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;

/// The bundled Steam libraries, shared by the backends.
public final class SteamNatives {
    private SteamNatives() {
    }

    /// Extracts the library for the current platform to a temporary file.
    public static Path extractLibrary() {
        String resource = nativeLibraryResource();
        String fileName = resource.substring(resource.lastIndexOf('/') + 1);

        try (InputStream in = SteamNatives.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Native library not found on classpath: " + resource);
            }
            Path dir = Files.createTempDirectory("controlify-steam");
            Path lib = dir.resolve(fileName);
            Files.copy(in, lib, StandardCopyOption.REPLACE_EXISTING);
            lib.toFile().deleteOnExit();
            dir.toFile().deleteOnExit();
            return lib;
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to extract native library " + resource, e);
        }
    }

    private static String nativeLibraryResource() {
        String os = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        String arch = System.getProperty("os.arch").toLowerCase(Locale.ROOT);
        boolean x64 = arch.equals("amd64") || arch.equals("x86_64");
        boolean arm64 = arch.equals("aarch64") || arch.equals("arm64");

        if (os.contains("win")) {
            if (x64) return "/win64/steam_api64.dll";
        } else if (os.contains("mac") || os.contains("darwin")) {
            return "/osx/libsteam_api.dylib"; // universal binary
        } else if (os.contains("linux")) {
            if (x64) return "/linux64/libsteam_api.so";
            if (arm64) return "/linuxarm64/libsteam_api.so";
        }
        throw new UnsupportedOperationException("Unsupported platform for Steam API: " + os + " / " + arch);
    }
}
