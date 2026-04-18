package game.skill.impl;

import game.hero.Hero;
import game.hero.Mage;
import game.skill.Skills;

public class PillarofFlame implements Skills {
    @Override
    public void use(Hero self, Hero target){
        int damage = 200;
        target.takeDamage(damage);
        self.mana -= 30;
        if(self instanceof Mage){
            Mage m = (Mage) self;
            m.addmagicPower(0.2f);
        }
        System.out.println(self.name + "使用技能：" + getName());
    };
    @Override
    public String getName() {
        return "嗯,火烧起来了。";
    }
}
