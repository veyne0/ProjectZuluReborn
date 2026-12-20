package com.projectzulu.AI;

import com.projectzulu.entity.Haunted_Armor;
import com.projectzulu.entity.box_monster;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class haunted_armor_goal extends MeleeAttackGoal {
    Haunted_Armor h;

    public haunted_armor_goal(Haunted_Armor hd ,double d,boolean i){
        super(hd ,d,i);
        this.h=hd;

    }
    @Override
    public boolean canUse(){
        if(this.h.get_h_Is_Camouflage()){
            return  false;
        }
        return true;

    }


}
