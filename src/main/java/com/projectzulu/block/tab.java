package com.projectzulu.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


import static com.projectzulu.block.block.*;

public class tab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
          DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "project_zulu_reborn");


    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOWN_TAB =
            CREATIVE_MODE_TABS.register("project_zulu_reborn_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("project_zulu_reborn"))
                    .icon(() -> new ItemStack(ALOEVERA_ITEM.get()))
                    .displayItems((params, output) -> {
                        output.accept(COCONUT_ITEM.get());

// 植物 / 花草
                        output.accept(ALOEVERA_ITEM.get());
                        output.accept(NIGHTBLOOM_ITEM.get());
                        output.accept(CREEPERBLOSSOM_ITEM.get());
                        output.accept(TUMBLEWEED_ITEM.get());

// 砂土 / 流沙
                        output.accept(WATEREDDIRT_ITEM.get());
                        output.accept(QUICKSAND_ITEM.get());

// 矿物块
                        output.accept(JASPER_ITEM.get());

// 棕榈树系列
                        output.accept(PALMTREELOG_ITEM.get());
                        output.accept(PALMTREEPLANK_ITEM.get());
                        output.accept(PALMTREESLAB_ITEM.get());
                        output.accept(PALMTREEDOUBLESLAB_ITEM.get());
                        output.accept(PALMTREESTAIRS_ITEM.get());
                        output.accept(PALMTREELEAVES_ITEM.get());
                        output.accept(PALMTREESAPLING_ITEM.get());

// 装饰 / 机制方块
                        output.accept(SPIKES_ITEM.get());
                        /*output.accept(CAMPFIRE_ITEM.get());*/
                        output.accept(MOBSKULLS_ITEM.get());
                        output.accept(TOMBSTONE_ITEM.get());
                        output.accept(UNIVERSALFLOWERPOT_ITEM.get());
                        output.accept(BREWINGSTANDSINGLE_ITEM.get());
                        output.accept(BREWINGSTANDTRIPLE_ITEM.get());
                        output.accept(LIMITEDMOBSPAWNER_ITEM.get());

                    })
                    .build());
}
