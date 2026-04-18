package game.skill;

import game.hero.Hero;

/*
Skill接口主要解决三个问题
1. 不同英雄拥有不同技能
2. 技能可以扩展（以后可以无限增加）
3. 技能与英雄解耦
*/
public interface Skills {
    void use(Hero self , Hero target);
    String getName();
}

