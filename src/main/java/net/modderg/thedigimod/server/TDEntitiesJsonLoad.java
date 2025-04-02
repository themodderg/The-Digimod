package net.modderg.thedigimod.server;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.moddiscovery.ModFile;
import net.minecraftforge.forgespi.locating.IModFile;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

public class TDEntitiesJsonLoad {
    private static final Map<String, JsonObject> DIGIMON_DATA = new HashMap<>();

    public static Map<String, JsonObject> getDigimonData() {
        return DIGIMON_DATA;
    }

    public static void loadDigimonData() {

        for (String file : getDigimonFiles()) {
            String path = "/data/thedigimod/digimon/" + file + ".json";
            try (InputStream stream = TDEntitiesJsonLoad.class.getResourceAsStream(path);
                 InputStreamReader reader = new InputStreamReader(stream)) {
                JsonElement element = JsonParser.parseReader(reader);
                if (element.isJsonObject())
                    DIGIMON_DATA.put(file, element.getAsJsonObject());
            } catch (Exception e) {
                System.err.println("Failed to load Digimon JSON: " + file + ".json");
                e.printStackTrace();
            }
        }
    }

    public static List<String> getDigimonFiles() {
        List<String> digimonFiles = new ArrayList<>();

        IModFile modFile = ModList.get().getModFileById("thedigimod").getFile();
        Path digimonDir = modFile.findResource("data/thedigimod/digimon");

        try (Stream<Path> paths = Files.walk(digimonDir)) {
            paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".json"))
                    .forEach(path -> {
                        String name = path.getFileName().toString().replace(".json", "");
                        digimonFiles.add(name);
                    });
        } catch (IOException e) {
            e.printStackTrace();
        }

        return digimonFiles;
    }


    public static JsonObject getDigimonData(String name) {
        return DIGIMON_DATA.get(name);
    }

}
