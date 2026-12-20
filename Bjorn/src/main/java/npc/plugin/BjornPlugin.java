package npc.plugin;

import com.google.gson.Gson;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.npc.entities.NPCEntity;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;

public class BjornPlugin extends JavaPlugin {

    private static final Logger LOG = Logger.getLogger("EldNpc");
    private BjornSpawnConfig config;

    public BjornPlugin(JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        LOG.info("[EldNpc] BjornPlugin: setup");
        loadConfig();
    }

    @Override
    protected void start() {
        LOG.info("[EldNpc] BjornPlugin: start. Role: " + config.roleId);
    }

    @Override
    protected void shutdown() {
        LOG.info("[EldNpc] BjornPlugin: shutdown");
    }

    private void loadConfig() {
        config = new BjornSpawnConfig();
        try {
            Path file = getDataDirectory().resolve("bjorn-spawn.json");
            if (Files.exists(file)) {
                config = new Gson().fromJson(Files.readString(file), BjornSpawnConfig.class);
            } else {
                Files.createDirectories(getDataDirectory());
                Files.writeString(file, new Gson().toJson(config));
            }
        } catch (Exception e) {
            LOG.warning("[EldNpc] Конфиг не прочитан, использую значения по умолчанию: " + e);
        }
    }

    public void spawnBjorn(World world) {
        NPCEntity npc = new NPCEntity(world);
        npc.setRoleName(config.roleId);
        LOG.info("[EldNpc] Бьёрн создан, координаты из конфига: "
                + config.x + " " + config.y + " " + config.z);
    }

    public static class BjornSpawnConfig {
        public String worldName = "overworld";
        public String roleId = "EldNpc_Bjorn";
        public double x = 0.0, y = 64.0, z = 0.0;
    }
}
