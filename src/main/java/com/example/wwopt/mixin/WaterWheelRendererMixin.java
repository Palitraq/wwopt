package com.example.wwopt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.example.wwopt.WWOptConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelRenderer;

import net.createmod.catnip.render.SuperBufferFactory;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(WaterWheelRenderer.class)
public class WaterWheelRendererMixin {

    @Inject(method = "getRotatedModel", at = @At("HEAD"), cancellable = true)
    private void onGetRotatedModel(WaterWheelBlockEntity be, BlockState state, CallbackInfoReturnable<SuperByteBuffer> cir) {
        if (!WWOptConfig.isEnabled())
            return;

        BakedModel model = Minecraft.getInstance()
            .getBlockRenderer()
            .getBlockModel(Blocks.OAK_PLANKS.defaultBlockState());
        cir.setReturnValue(SuperBufferFactory.getInstance().createForBlock(
            model, Blocks.OAK_PLANKS.defaultBlockState(), new PoseStack()));
        cir.cancel();
    }
}
