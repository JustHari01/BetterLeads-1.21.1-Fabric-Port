package com.github.quaoz.betterleads.mixin;
import net.minecraft.world.entity.monster.EnderMan;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderMan.class)
abstract class EndermanMixin {
    @Inject(method="teleport(DDD)Z",at=@At("HEAD"),cancellable=true)
    private void betterleads$stay(double x,double y,double z,CallbackInfoReturnable<Boolean> cir) {
        if(((EnderMan)(Object)this).isLeashed()) cir.setReturnValue(false);
    }
}
