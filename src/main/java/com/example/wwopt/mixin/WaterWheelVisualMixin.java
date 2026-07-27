package com.example.wwopt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.example.wwopt.WWOptConfig;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelVisual;

import dev.engine_room.flywheel.api.model.Model;
import dev.engine_room.flywheel.lib.model.baked.BakedModelBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.level.block.Blocks;

@Mixin(WaterWheelVisual.class)
public class WaterWheelVisualMixin {

    @Inject(method = "createModel", at = @At("HEAD"), cancellable = true)
    private static void onCreateModel(WaterWheelVisual.ModelKey key, CallbackInfoReturnable<Model> cir) {
        if (!WWOptConfig.isEnabled())
            return;

        BakedModel model = Minecraft.getInstance()
            .getBlockRenderer()
            .getBlockModel(Blocks.OAK_PLANKS.defaultBlockState());
        cir.setReturnValue(new BakedModelBuilder(model).build());
        cir.cancel();
    }
}
