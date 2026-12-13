package com.example.ultramobs.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Level;

import java.lang.reflect.Field;

public class UltraCreeper extends Creeper {
    public static final int EXPLOSION_POWER = 30;

    public UltraCreeper(EntityType<? extends Creeper> type, Level level) {
        super(type, level);
        setExplosionRadius(EXPLOSION_POWER);
    }

    public static AttributeSupplier.Builder createUltraAttributes() {
        return Creeper.createAttributes()
                .add(Attributes.SCALE, 2.75)
                .add(Attributes.MAX_HEALTH, 100.0);
    }

    private void setExplosionRadius(int radius) {
        try {
            Field f = Creeper.class.getDeclaredField("explosionRadius");
            f.setAccessible(true);
            f.setInt(this, radius);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Could not set Ultra Creeper explosion radius", e);
        }
    }
}
