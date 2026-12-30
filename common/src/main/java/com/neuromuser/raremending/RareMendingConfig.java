package com.neuromuser.raremending;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class RareMendingConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = "raremending.json";

    public double mendingChance = 0.04;
    public List<String> additionalTables = new ArrayList<>();

    public static RareMendingConfig load(Path configDir) {
        Path path = configDir.resolve(FILE_NAME);
        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                RareMendingConfig config = GSON.fromJson(reader, RareMendingConfig.class);
                if (config != null) {
                    if (config.additionalTables == null) {
                        config.additionalTables = new ArrayList<>();
                    }
                    return config;
                }
            } catch (IOException | RuntimeException e) {
                RareMending.LOGGER.error("Failed to read {}, using defaults.", FILE_NAME, e);
            }
        }

        RareMendingConfig defaults = new RareMendingConfig();
        defaults.save(configDir);
        return defaults;
    }

    public void save(Path configDir) {
        Path path = configDir.resolve(FILE_NAME);
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                GSON.toJson(this, writer);
            }
        } catch (IOException e) {
            RareMending.LOGGER.error("Failed to write {}.", FILE_NAME, e);
        }
    }
}
