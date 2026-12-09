package dk.jsdfj.villageroverride;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class VillagerOverrideConfig {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Gson GSON = new GsonBuilder()
            .setStrictness(Strictness.LENIENT)
            .setPrettyPrinting()
            .create();

    private static Path file;
    private static VillagerTypes type = VillagerTypes.BIOME;

    private VillagerOverrideConfig() {
    }

    public static void load(Path configDirectory) {
        file = configDirectory.resolve("villageroverride.json5");
        type = VillagerTypes.BIOME;
        if (!Files.exists(file)) {
            return;
        }

        try (var reader = Files.newBufferedReader(file)) {
            Settings settings = GSON.fromJson(reader, Settings.class);
            if (settings != null && settings.type() != null) {
                type = settings.type();
            }
        } catch (IOException | JsonParseException e) {
            LOGGER.warn("Could not read Villager Override settings from {}", file, e);
        }
    }

    public static VillagerTypes type() {
        return type;
    }

    public static boolean save(VillagerTypes newType) {
        if (type == newType) {
            return true;
        }

        try {
            Files.createDirectories(file.getParent());
            Path temporaryFile = Files.createTempFile(file.getParent(), "villageroverride-", ".tmp");
            try {
                Files.writeString(temporaryFile, GSON.toJson(new Settings(newType)) + "\n");
                try {
                    Files.move(temporaryFile, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                } catch (AtomicMoveNotSupportedException e) {
                    Files.move(temporaryFile, file, StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(temporaryFile);
            }
            type = newType;
            return true;
        } catch (IOException e) {
            LOGGER.error("Could not save Villager Override settings to {}", file, e);
            return false;
        }
    }

    private record Settings(VillagerTypes type) {
    }
}
