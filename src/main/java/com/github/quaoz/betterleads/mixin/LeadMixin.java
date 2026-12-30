package com.github.quaoz.betterleads.mixin;

import static com.github.quaoz.betterleads.BetterLeads.Option.*;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.*;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.monster.Enemy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Mob.class, AbstractVillager.class, AmbientCreature.class, Panda.class, Turtle.class, WaterAnimal.class})
abstract class LeadMixin {
    @Inject(method="canBeLeashed",at=@At("RETURN"),cancellable=true)
    private void betterleads$allow(CallbackInfoReturnable<Boolean> cir) {
        if(cir.getReturnValueZ()) return;
        Object mob=this;
        if(mob instanceof AbstractVillager && MERCHANTS.enabled
          || mob instanceof AmbientCreature && AMBIENTS.enabled
          || mob instanceof Panda && PANDAS.enabled
          || mob instanceof Turtle && TURTLES.enabled
          || mob instanceof WaterAnimal && WATER_CREATURES.enabled
          || mob instanceof Enemy && HOSTILES.enabled) cir.setReturnValue(true);
    }
}
