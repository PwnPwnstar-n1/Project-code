package game.skill.impl;

import game.hero.Assassin;
import game.hero.Hero;
import game.skill.Skills;

public class Rake implements Skills {
    @Override
    public void use(Hero self, Hero target){
        int damage = 100;
        target.takeDamage(damage);
        self.mana -= 30;
        if(self instanceof Assassin ){
            Assassin a = (Assassin) self;
            a.addcrit(self,0.2f);
        }
        System.out.println(self.name + "使用技能：" + getName());
    };
    @Override
    public String getName() {
        return "死人的味道";
    }
}
