package dev.virion.physicsbow;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PhysicsBowMod implements ModInitializer {
    public static final String MOD_ID = "physicsbow";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Physics Bow loaded");
    }
}
