package com.example.realtnt.mixin;

import net.minecraft.world.entity.item.PrimedTnt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PrimedTnt.class)
public class TNTMixin {
    @Shadow
    private float explosionPower;

    @Inject(method = "<init>*", at = @At("RETURN"))
    private void changeExplosionPower(CallbackInfo ci) {
        this.explosionPower = 4.0F*6;
    }
}
