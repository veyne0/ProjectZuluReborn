package com.projectzulu.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class entity_register {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, "project_zulu_reborn");

    public static final DeferredHolder<EntityType<?>, EntityType<mummy>> MUMMY =
            ENTITY_TYPES.register("mummy", () -> EntityType.Builder.of(
                    mummy::new,
                    MobCategory.MONSTER
            ).sized(0.6f, 1.8f).build("mummy"));
    public static final DeferredHolder<EntityType<?>, EntityType<box_monster>> BOX_MONSTER =
            ENTITY_TYPES.register("box_monster", () -> EntityType.Builder.of(
                    box_monster::new,
                    MobCategory.MONSTER
            ).sized(2f, 1.5f).build("box_monster"));
    public static final DeferredHolder<EntityType<?>, EntityType<Haunted_Armor>> HAUNTED_ARMOR =
            ENTITY_TYPES.register("haunted_armor", () -> EntityType.Builder.of(
                    Haunted_Armor::new,
                    MobCategory.MONSTER
            ).sized(0.6f, 1.8f).build("haunted_armor"));

    public static final DeferredHolder<EntityType<?>, EntityType<Minotaur>> MINOTAUR =
            ENTITY_TYPES.register("minotaur", () -> EntityType.Builder.of(
                    Minotaur::new,
                    MobCategory.MONSTER
            ).sized(1.0f, 2.5f).build("minotaur"));



}
