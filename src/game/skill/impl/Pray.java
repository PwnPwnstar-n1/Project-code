package game.skill.impl;

import game.hero.Hero;
import game.hero.Support;
import game.skill.Skills;

public class Pray implements Skills {
    @Override
    public void use(Hero self, Hero target){
        self.mana -= 30;
        if(self instanceof Support ){
            Support s = (Support) self;
            s.addhp(100);
        }
        System.out.println(self.name + "使用技能：" + getName());
    };
    @Override
    public String getName() {
        return "只要我还活着,就不会有人遭受苦难.";
    }
}