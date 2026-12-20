package com.projectzulu.AI;

import com.projectzulu.entity.box_monster;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;

public class box_monster_attck_goal extends NearestAttackableTargetGoal {
    box_monster box;
    public box_monster_attck_goal(box_monster bm){
        super(bm,Player.class,true);
        box=bm;


    }
    @Override
    public  boolean canUse(){
        if(box.get_Is_Camouflage()){
            return false;

        }
        super.canUse();
        return  true;

    }
}
