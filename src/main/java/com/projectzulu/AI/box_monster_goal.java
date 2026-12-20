package com.projectzulu.AI;

import com.projectzulu.entity.box_monster;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;

public class box_monster_goal extends MeleeAttackGoal {
    box_monster bm;

    public box_monster_goal(box_monster box ,double d,boolean i){
        super(box ,d,i);
        this.bm=box;

    }
    @Override
    public boolean canUse(){
        if(this.bm.get_Is_Camouflage()){
            return  false;
        }
        return true;

    }

}
