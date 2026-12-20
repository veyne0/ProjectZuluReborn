package com.projectzulu.AI;

import com.projectzulu.entity.Haunted_Armor;
import com.projectzulu.entity.box_monster;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;

public class haunted_armor_attck_goal extends NearestAttackableTargetGoal {
    Haunted_Armor h;
    double maxrange;

    public haunted_armor_attck_goal(Haunted_Armor hd) {
        super(hd, Player.class, true);
        this.h = hd;


    }

    @Override
    public boolean canUse() {
        if (h.get_h_Is_Camouflage()) {
            return false;

        }
        super.canUse();
        return true;
    }
}