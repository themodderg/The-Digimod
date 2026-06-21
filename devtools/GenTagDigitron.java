import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GenTagDigitron {
    public static void main(String[] args) throws Exception {
        Path repoRoot = Paths.get("").toAbsolutePath();
        Path digimonDir = repoRoot.resolve("src/main/resources/data/thedigimod/digimon");
        Path outputFile = repoRoot.resolve("src/main/resources/data/thedigimod/tags/entity_types/drops/black_digitron.json");

        if (!Files.isDirectory(digimonDir)) {
            throw new IllegalStateException("Digimon directory not found: " + digimonDir);
        }

        File[] jsonFiles = digimonDir.toFile().listFiles((dir, name) -> name.endsWith(".json"));
        if (jsonFiles == null) {
            throw new IllegalStateException("Unable to list JSON files in: " + digimonDir);
        }

        List<String> values = new ArrayList<>();

        for (File file : jsonFiles) {
            String content = Files.readString(file.toPath(), StandardCharsets.UTF_8);
            JsonObject root = JsonParser.parseString(content).getAsJsonObject();

            if (root.has("digitron") && !root.get("digitron").isJsonNull()) {
                String digitron = root.get("digitron").getAsString().trim();
                if (!digitron.isEmpty()) {
                    values.add("thedigimod:" + digitron);
                }
            }
        }

        Collections.sort(values);

        JsonObject out = new JsonObject();
        out.addProperty("replace", false);

        JsonArray array = new JsonArray();
        for (String value : values) {
            array.add(value);
        }
        out.add("values", array);

        Files.createDirectories(outputFile.getParent());

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Files.writeString(outputFile, gson.toJson(out) + System.lineSeparator(), StandardCharsets.UTF_8);

        System.out.println("Wrote " + values.size() + " entries to " + outputFile);
    }
}
