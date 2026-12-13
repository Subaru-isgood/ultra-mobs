package com.example.ultramobs;

import com.example.ultramobs.entity.UltraCreeper;
import com.example.ultramobs.entity.UltraZombie;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<UltraZombie> ULTRA_ZOMBIE = register("ultra_zombie",
            EntityType.Builder.of(UltraZombie::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .clientTrackingRange(10));

    public static final EntityType<UltraCreeper> ULTRA_CREEPER = register("ultra_creeper",
            EntityType.Builder.of(UltraCreeper::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.7f)
                    .clientTrackingRange(10));

    private static <T extends net.minecraft.world.entity.Entity> EntityType<T> register(
            String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(UltraMobs.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(ULTRA_ZOMBIE, UltraZombie.createUltraAttributes());
        FabricDefaultAttributeRegistry.register(ULTRA_CREEPER, UltraCreeper.createUltraAttributes());
    }
}
