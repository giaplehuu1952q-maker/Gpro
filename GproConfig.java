package vn.gpro.client.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class GproConfig {
    private static final Path FILE = Path.of("config", "gproclient.properties");
    private static final Properties VALUES = new Properties();

    private GproConfig() {}

    public static synchronized void load() {
        try {
            Files.createDirectories(FILE.getParent());
            if (Files.exists(FILE)) {
                try (InputStream in = Files.newInputStream(FILE)) {
                    VALUES.load(in);
                }
            }
        } catch (IOException exception) {
            System.err.println("[Gpro] Could not load config: " + exception.getMessage());
        }
    }

    public static synchronized boolean getBoolean(String key, boolean fallback) {
        return Boolean.parseBoolean(VALUES.getProperty(key, Boolean.toString(fallback)));
    }

    public static synchronized void setBoolean(String key, boolean value) {
        VALUES.setProperty(key, Boolean.toString(value));
        save();
    }

    public static synchronized void save() {
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                VALUES.store(out, "Gpro Client configuration");
            }
        } catch (IOException exception) {
            System.err.println("[Gpro] Could not save config: " + exception.getMessage());
        }
    }
}
