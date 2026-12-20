package com.projectzulu.entity;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = "project_zulu_reborn")
public class entity_attribute {
    @SubscribeEvent
    public static void onAttributeCreation(EntityAttributeCreationEvent event) {
        event.put(entity_register.MUMMY.get(), mummy.createAttributes().build());
        event.put(entity_register.BOX_MONSTER.get(), box_monster.createAttributes().build());
        event.put(entity_register.HAUNTED_ARMOR.get(), Haunted_Armor.createAttributes().build());
        event.put(entity_register.MINOTAUR.get(), Haunted_Armor.createAttributes().build());

    }

}
