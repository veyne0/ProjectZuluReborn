package com.projectzulu;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class entity_sound {
    public static class ModSounds {
        public static final DeferredRegister<SoundEvent> SOUNDS =
                DeferredRegister.create(Registries.SOUND_EVENT, "project_zulu_reborn");



        public static final DeferredHolder<SoundEvent, SoundEvent> MUMMY_HURT =
                SOUNDS.register("mummy_hurt", () ->
                        SoundEvent.createVariableRangeEvent(
                                ResourceLocation.fromNamespaceAndPath("project_zulu_reborn", "mummy_hurt")
                        ));

        public static final DeferredHolder<SoundEvent, SoundEvent> HAUNTED_ARMOR_HURT =
                SOUNDS.register("haunted_armor_hurt", () ->
                        SoundEvent.createVariableRangeEvent(
                                ResourceLocation.fromNamespaceAndPath("project_zulu_reborn", "haunted_armor_hurt")));
        public static final DeferredHolder<SoundEvent, SoundEvent> BOX_MONSTER_HURT =
                SOUNDS.register("box_monster_hurt", () ->
                        SoundEvent.createVariableRangeEvent(
                                ResourceLocation.fromNamespaceAndPath("project_zulu_reborn", "box_monster_hurt")));
        public static final DeferredHolder<SoundEvent, SoundEvent> MINOTAUR_HURT =
                SOUNDS.register("minotaur_hurt", () ->
                        SoundEvent.createVariableRangeEvent(
                                ResourceLocation.fromNamespaceAndPath("project_zulu_reborn", "minotaur_hurt")));





}}
