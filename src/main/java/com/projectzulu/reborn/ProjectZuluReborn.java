package com.projectzulu.reborn;

import com.mojang.logging.LogUtils;
import com.projectzulu.block.block;
import com.projectzulu.block.tab;
import com.projectzulu.entity.entity_register;
import com.projectzulu.entity_sound;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ProjectZuluReborn.MOD_ID)
public class ProjectZuluReborn {
    public static final String MOD_ID = "project_zulu_reborn";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ProjectZuluReborn(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("Project Zulu: Reborn loaded");
        entity_register.ENTITY_TYPES.register(modEventBus);
        entity_sound.ModSounds.SOUNDS.register(modEventBus);
        block.BLOCKS.register(modEventBus);
        block.ITEMS.register(modEventBus);
        tab.CREATIVE_MODE_TABS.register(modEventBus);
    }

}
