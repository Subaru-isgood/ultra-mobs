package com.example.ultramobs;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModItems {
    public static final Item ULTRA_ZOMBIE_SPAWN_EGG = spawnEgg("ultra_zombie_spawn_egg", ModEntities.ULTRA_ZOMBIE);
    public static final Item ULTRA_CREEPER_SPAWN_EGG = spawnEgg("ultra_creeper_spawn_egg", ModEntities.ULTRA_CREEPER);

    private static Item spawnEgg(String name, EntityType<? extends net.minecraft.world.entity.Mob> type) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(UltraMobs.MOD_ID, name));
        Item item = new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(type));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void register() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(output -> {
            output.accept(ULTRA_ZOMBIE_SPAWN_EGG);
            output.accept(ULTRA_CREEPER_SPAWN_EGG);
        });
    }
}
