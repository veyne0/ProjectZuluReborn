package com.projectzulu.entity;


import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@EventBusSubscriber(modid = "project_zulu_reborn", value = Dist.CLIENT)
public class entity_render {
    @SubscribeEvent // 仅客户端
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(
                entity_register.MUMMY.get(),
                ctx -> new GeoEntityRenderer<>(ctx, entity_register.MUMMY.get())
        );
        event.registerEntityRenderer(
                entity_register.BOX_MONSTER.get(),
                ctx -> new GeoEntityRenderer<>(ctx, entity_register.BOX_MONSTER.get())
        );
        event.registerEntityRenderer(
                entity_register.HAUNTED_ARMOR.get(),
                ctx -> new GeoEntityRenderer<>(ctx, entity_register.HAUNTED_ARMOR.get())
        );
        event.registerEntityRenderer(
                entity_register.MINOTAUR.get(),
                ctx -> new GeoEntityRenderer<>(ctx, entity_register.MINOTAUR.get())
        );

    }
}
