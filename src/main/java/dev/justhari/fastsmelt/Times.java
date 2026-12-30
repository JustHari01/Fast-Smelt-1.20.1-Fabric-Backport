package dev.justhari.fastsmelt;

import java.io.*;
import java.nio.file.*;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.item.crafting.RecipeType;
import org.slf4j.LoggerFactory;

public final class Times {
    private static final Properties config = read();
    private static final int furnace = ticks("furnace"), smoker = ticks("smoker"),
        blast = ticks("blast_furnace"), campfire = ticks("campfire");
    public static final boolean modded = config != null && Boolean.parseBoolean(config.getProperty("include_modded", "false"));

    private static Properties read() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("fastsmelt.properties");
        Properties p = new Properties();
        try {
            if (Files.notExists(file)) {
                Files.createDirectories(file.getParent());
                Files.writeString(file, "# 0 keeps original timing. Restart after editing.\nfurnace=1\nblast_furnace=1\nsmoker=1\ncampfire=1\ninclude_modded=false\n", StandardOpenOption.CREATE_NEW);
            }
            try (Reader in = Files.newBufferedReader(file)) { p.load(in); }
        } catch (IOException | IllegalArgumentException ex) {
            LoggerFactory.getLogger("FastSmelt").warn("Cannot read config, using vanilla times", ex);
            return null;
        }
        return p;
    }
    private static int ticks(String key) {
        if (config == null) return 0;
        try {
            int value = Integer.parseInt(config.getProperty(key, "1").trim());
            if (value >= 0 && value <= 32767) return value;
        } catch (NumberFormatException ignored) {}
        LoggerFactory.getLogger("FastSmelt").warn("Invalid {} timing, retaining original", key);
        return 0;
    }
    public static int get(RecipeType<?> type) {
        if (type == RecipeType.SMELTING) return furnace;
        if (type == RecipeType.BLASTING) return blast;
        if (type == RecipeType.SMOKING) return smoker;
        if (type == RecipeType.CAMPFIRE_COOKING) return campfire;
        return 0;
    }
}
