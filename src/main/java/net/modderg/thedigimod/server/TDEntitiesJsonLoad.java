package net.modderg.thedigimod.server;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class TDEntitiesJsonLoad {
        private static final Map<String, JsonObject> DIGIMON_DATA = new HashMap<>();

    public static void loadDigimonData() {
        String[] digimonFiles = {"agumon.json", "gabumon.json"};

        for (String file : digimonFiles) {
            String path = "/data/thedigimod/digimon/" + file;
            try (InputStream stream = TDEntitiesJsonLoad.class.getResourceAsStream(path);
                 InputStreamReader reader = new InputStreamReader(stream)) {
                JsonElement element = JsonParser.parseReader(reader);
                if (element.isJsonObject()) {
                    DIGIMON_DATA.put(file.replace(".json", ""), element.getAsJsonObject());
                }
            } catch (Exception e) {
                System.err.println("Failed to load Digimon JSON: " + file);
                e.printStackTrace();
            }
        }
    }

    public static JsonObject getDigimonData(String name) {
        return DIGIMON_DATA.get(name);
    }
}
