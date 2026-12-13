package com.example.ultramobs;

import net.fabricmc.api.ModInitializer;

public class UltraMobs implements ModInitializer {
    public static final String MOD_ID = "ultra_mobs";

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
    }
}
