package com.github.quaoz.betterleads;

import com.mojang.brigadier.arguments.BoolArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import java.nio.file.*;
import java.io.IOException;
import java.util.*;
import static net.minecraft.commands.Commands.*;

public final class BetterLeads implements ModInitializer {
    public enum Option {
        MERCHANTS(true), HOSTILES(false), WATER_CREATURES(false), TURTLES(true),
        AMBIENTS(false), PANDAS(true), CHAIN_LEASHES(false);
        public final boolean initial;
        public volatile boolean enabled;
        Option(boolean value) { initial=enabled=value; }
        public String key() { return name().toLowerCase(Locale.ROOT).replace('_','-'); }
        String field() { return name().toLowerCase(Locale.ROOT)+(this==CHAIN_LEASHES?"":"_enabled"); }
    }
    private static final Path file=FabricLoader.getInstance().getConfigDir().resolve("betterleads.toml");

    static synchronized boolean save() {
        try {
            List<String> lines=new ArrayList<>();
            for (Option o:Option.values()) lines.add(o.field()+" = "+o.enabled);
            Path tmp=Files.createTempFile(file.getParent(),"betterleads",".tmp");
            Files.write(tmp,lines);
            Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch(IOException e) {
            org.slf4j.LoggerFactory.getLogger("BetterLeads").error("Could not save settings",e);
            return false;
        }
    }

    public void onInitialize() {
        if (!Files.exists(file)) save();
        else try {
            for(String line:Files.readAllLines(file)){
                String[] pair=line.split("#",2)[0].split("=",2);
                if(pair.length!=2) continue;
                String value=pair[1].trim();
                for(Option o:Option.values())
                    if(o.field().equals(pair[0].trim()) && (value.equals("true")||value.equals("false")))
                        o.enabled=Boolean.parseBoolean(value);
            }
        } catch(IOException e) {throw new java.io.UncheckedIOException(e);}
        UseEntityCallback.EVENT.register((player,world,hand,entity,hit)->{
            if(!Option.CHAIN_LEASHES.enabled || !player.isShiftKeyDown() || player.isSpectator()
                || !player.getItemInHand(hand).is(Items.LEAD) || !(entity instanceof Mob target)
                || !target.canHaveALeashAttachedToIt()) return InteractionResult.PASS;
            var held=world.getEntitiesOfClass(Mob.class,AABB.ofSize(target.position(),14,14,14),
                m->m.isAlive() && m.getLeashHolder()==player);
            if(held.isEmpty()) return InteractionResult.PASS;
            if(!world.isClientSide) for(Mob mob:held) mob.setLeashedTo(target,true);
            return InteractionResult.sidedSuccess(world.isClientSide);
        });
        CommandRegistrationCallback.EVENT.register((dispatcher,registry,env)->{
            var root=literal("betterleads").requires(s->s.hasPermission(2));
            for(Option o:Option.values()) root.then(literal(o.key()).then(argument("value",BoolArgumentType.bool()).executes(ctx->{
                o.enabled=BoolArgumentType.getBool(ctx,"value");
                boolean saved=save();
                ctx.getSource().sendSuccess(()->Component.literal(o.key()+" = "+o.enabled+(saved?"":" (not saved)")),true);
                return saved?1:0;
            })));
            root.then(literal("reset").executes(ctx->{
                for(Option o:Option.values()) o.enabled=o.initial;
                boolean saved=save();
                ctx.getSource().sendSuccess(()->Component.literal(saved?"BetterLeads defaults restored":"Defaults restored in memory only"),true);
                return saved?1:0;
            }));
            dispatcher.register(root);
        });
    }
}
