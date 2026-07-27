package com.example.wwopt;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;

import java.lang.reflect.Field;

public class ClientRefresh {

    public static void refresh() {
        if (FMLEnvironment.dist != Dist.CLIENT)
            return;

        try {
            Class<?> visualClass = Class.forName("com.simibubi.create.content.kinetics.waterwheel.WaterWheelVisual");
            Field cacheField = visualClass.getDeclaredField("MODEL_CACHE");
            cacheField.setAccessible(true);
            Object cache = cacheField.get(null);
            if (cache != null) {
                cache.getClass().getMethod("clear").invoke(cache);
            }
        } catch (Exception e) {
        }

        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            mc.execute(() -> mc.levelRenderer.allChanged());
        }
    }
}
