package game.skill.impl;

import game.hero.Hero;
import game.hero.Warrior;
import game.skill.Skills;

public class DemaciaJustice implements Skills {
    @Override
    public void use(Hero self, Hero target){
        int damage = 100;
        target.takeDamage(damage);
        if(self instanceof Warrior){
            Warrior w = (Warrior) self;
            w.addDamageReduce(0.2f);
        }
        System.out.println(self.name + "使用技能：" + getName());
    };
    @Override
    public String getName() {
        return "德玛西亚正义!";
    }
}