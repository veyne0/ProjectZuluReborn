package com.projectzulu.entity;

import com.projectzulu.AI.box_monster_attck_goal;
import com.projectzulu.AI.box_monster_goal;
import com.projectzulu.entity_sound;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.constant.DefaultAnimations;
import software.bernie.geckolib.util.GeckoLibUtil;

public class box_monster extends PathfinderMob implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public box_monster(EntityType<? extends box_monster> type, Level level) {
        super(type,level);
    }
    public static AttributeSupplier.Builder createAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.5D)
                .add(Attributes.ATTACK_DAMAGE, 2.0D)
                .add(Attributes.FOLLOW_RANGE, 35.0D)
                .add(Attributes.ARMOR, 6.0D);

    }
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(1,new box_monster_goal(this,0.5D,false));
        this.targetSelector.addGoal(1, new box_monster_attck_goal(this));

    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "state", 5, state -> {
            if (this.get_Is_Camouflage()) {
                return state.setAndContinue(RawAnimation.begin().thenLoop("misc.disguised"));
            }
            return state.setAndContinue(DefaultAnimations.IDLE);
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand){
        if(!this.level().isClientSide && this.get_Is_Camouflage()){
            this.set_Is_Camouflage(false);
            return  InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }
    private static final EntityDataAccessor<Boolean> is_Camouflage =
            SynchedEntityData.defineId(box_monster.class, EntityDataSerializers.BOOLEAN);

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(is_Camouflage, true);

    }
    public void set_Is_Camouflage(boolean i){
        this.entityData.set(is_Camouflage,i);

    }
    public boolean get_Is_Camouflage(){
        return this.entityData.get(is_Camouflage);

    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return entity_sound.ModSounds.BOX_MONSTER_HURT.get();
    }
}
