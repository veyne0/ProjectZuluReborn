package com.projectzulu.AI;

import com.projectzulu.entity.Minotaur;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;


import static net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED;

public class Minotaur_goal extends MeleeAttackGoal {
    Minotaur mt;
    int count;
    int count1;

    public Minotaur_goal(Minotaur m ,double d,boolean i){
        super(m ,d,i);
        this.mt=m;

    }
    @Override
    public void tick(){
        count1 ++;
        if(count1==300) {
            this.mt.getAttributes().getInstance(MOVEMENT_SPEED).setBaseValue(0.5D);
        }

        if(count1==360){
            this.mt.getAttributes().getInstance(MOVEMENT_SPEED).setBaseValue(0.25D);
            count1=0;
        }


        super.tick();

    }
    @Override
    public void stop(){
        super.stop();
        this.mt.getAttributes().getInstance(MOVEMENT_SPEED).setBaseValue(0.25D);
        count1=0;
    }
}
