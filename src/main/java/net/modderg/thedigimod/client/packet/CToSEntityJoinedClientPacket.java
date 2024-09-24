package net.modderg.thedigimod.client.packet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;
import net.modderg.thedigimod.TheDigiMod;
import net.modderg.thedigimod.server.packet.PacketInit;
import net.modderg.thedigimod.server.packet.SToCLoadJsonDataPacket;
import net.modderg.thedigimod.server.entity.CustomDigimon;
import net.modderg.thedigimod.server.events.ForgeBusEvents;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.function.Supplier;

public class CToSEntityJoinedClientPacket {

    private final int id;


    public CToSEntityJoinedClientPacket(int id) {
        this.id = id;
    }

    public CToSEntityJoinedClientPacket(FriendlyByteBuf buffer) {
        this(buffer.readInt());
    }

    public void encode(FriendlyByteBuf buffer) {
        buffer.writeInt(id);
    }


    public void handle(Supplier<NetworkEvent.Context> context) {

        Entity entity = context.get().getSender().level().getEntity(id);
        if(entity instanceof CustomDigimon cd){
            JsonElement json = ForgeBusEvents.THE_DIGIMON_RELOAD_LISTENER.jsonMap.get(new ResourceLocation(TheDigiMod.MOD_ID, cd.getLowerCaseSpecies()));

            if(json != null){
                cd.jsonManager.applyJsonData(json, cd);

//                in case I ever need to write some stuff for every digimon on its json
//                JsonArray array = new JsonArray();
//                Arrays.stream(cd.getXpDrop()).forEach(array::add);
//                json.getAsJsonObject().add("xps", array);
//                saveJsonMapToFile(cd.getLowerCaseSpecies(), json);

                PacketInit.sendToAll(new SToCLoadJsonDataPacket(cd.getId(), json.toString()));
            }
        }
    }

    public void saveJsonMapToFile(String id, JsonElement json) {
        Path path = Paths.get("C:\\Users\\juanc\\OneDrive\\Escritorio\\mods\\The-Digimod\\src\\main\\resources\\data\\thedigimod\\digimon", id + ".json");

        try (FileWriter fileWriter = new FileWriter(path.toFile())) {

            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(json, fileWriter);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
