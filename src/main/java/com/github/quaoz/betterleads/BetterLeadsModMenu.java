package com.github.quaoz.betterleads;
import com.terraformersmc.modmenu.api.*;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.*;
import net.minecraft.network.chat.Component;
import static com.github.quaoz.betterleads.BetterLeads.Option;

public class BetterLeadsModMenu implements ModMenuApi {
    public ConfigScreenFactory<?> getModConfigScreenFactory() {return Editor::new;}
    static final class Editor extends Screen {
        final Screen parent;
        Editor(Screen parent){super(Component.translatable("betterleads.menu.title"));this.parent=parent;}
        protected void init(){
            int y=Math.max(1,(height-184)/2);
            for(Option o:Option.values()){
                String key="betterleads."+(o==Option.CHAIN_LEASHES?"chain":o.key().replace("-",""));
                Button button=Button.builder(text(key,o),b->{
                    o.enabled=!o.enabled;
                    if(!BetterLeads.save()) o.enabled=!o.enabled;
                    b.setMessage(text(key,o));
                }).bounds(width/2-120,y,240,20).tooltip(Tooltip.create(Component.translatable(key+".tooltip"))).build();
                button.active=minecraft.level==null || minecraft.hasSingleplayerServer();
                addRenderableWidget(button);
                y+=22;
            }
            Button reset=Button.builder(Component.translatable("controls.reset"),b->{
                for(Option o:Option.values()) o.enabled=o.initial;
                BetterLeads.save();
                rebuildWidgets();
            }).bounds(width/2-120,y,116,20).build();
            reset.active=minecraft.level==null || minecraft.hasSingleplayerServer();
            addRenderableWidget(reset);
            addRenderableWidget(Button.builder(Component.translatable("gui.done"),b->onClose()).bounds(width/2+4,y,116,20).build());
        }
        private Component text(String key,Option o){
            return Component.translatable(key+".option").append(": ").append(Component.translatable(o.enabled?"options.on":"options.off"));
        }
        public void onClose(){minecraft.setScreen(parent);}
    }
}
