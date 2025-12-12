package com.example.modlistmodifier.config;

import com.example.modlistmodifier.Tags;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import org.apache.commons.lang3.tuple.Pair;

import javax.annotation.Nonnull;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ConfigClass {
    private static Configuration config;

    public static final List<Pair<String, String>> addedMods = new ArrayList<>();
    public static final List<Pair<String, String>> removedMods = new ArrayList<>();

    public static void init(File configFile) {
        if (config == null) {
            config = new Configuration(configFile);
            config.load();
        }
        sync();
    }

    public static void sync() {
        final Property P_ADDED_MODS = config.get(
                Configuration.CATEGORY_GENERAL,
                "addedMods",
                new String[]{},
                "Add or supersede mods. \neg: modid@1.0.0"
        ).setValidationPattern(Pattern.compile("^[a-zA-Z0-9_-]+@.+$"));
        validifyStringArrayProperty(P_ADDED_MODS);
        addedMods.clear();
        addedMods.addAll(performProperty(P_ADDED_MODS));

        final Property P_REMOVED_MODS = config.get(
                Configuration.CATEGORY_GENERAL,
                "removedMods",
                new String[]{Tags.MOD_ID},
                "Remove mods to make them invisible to server. \neg: modid OR modid@1.0.0"
        ).setValidationPattern(Pattern.compile("^[a-zA-Z0-9_-]+(@.+)?$"));
        validifyStringArrayProperty(P_REMOVED_MODS);
        removedMods.clear();
        removedMods.addAll(performProperty(P_REMOVED_MODS));

        if (config.hasChanged()) {
            config.save();
        }
    }

    private static void validifyStringArrayProperty(@Nonnull Property property) {
        String[] rawList = property.getStringList();
        String[] validList = Arrays.stream(rawList)
                .filter(s -> property.getValidationPattern().matcher(s).matches())
                .toArray(String[]::new);
        if (validList.length < rawList.length) {
            property.set(validList);
        }
    }

    private static List<Pair<String, String>> performProperty(@Nonnull Property property) {
        return Arrays.stream(property.getStringList())
                .map(str -> {
                    int splitIndex = str.indexOf('@');
                    if (splitIndex == -1) {
                        return Pair.of(str, (String) null);
                    } else {
                        String modId = str.substring(0, splitIndex);
                        String version = str.substring(splitIndex + 1);
                        return Pair.of(modId, version);
                    }
                })
                .collect(Collectors.toList());
    }

    public static Configuration getConfig() {
        return config;
    }
}
