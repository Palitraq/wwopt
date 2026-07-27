package com.example.wwopt.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.example.wwopt.WWOptConfig;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;

@Mixin(WaterWheelBlockEntity.class)
public class WaterWheelBlockEntityMixin {

    @Inject(method = "lazyTick", at = @At("HEAD"), cancellable = true)
    private void onLazyTick(CallbackInfo ci) {
        if (WWOptConfig.isEnabled())
            ci.cancel();
    }
}
