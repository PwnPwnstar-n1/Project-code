package game.equipment;/*项目需求:
1. 英雄拥有装备
2. 装备增加属性
3. 装备可以从商店购买
4. 购买消耗 gold

项目结构:
game.equipment.Equipment（装备父类）
        ↑
        ├── game.equipment.equ1.Weapon（武器）
        ├── game.equipment.equ1.Armor（护甲）
        └── game.equipment.equ1.Accessory（饰品）

game.hero.Hero（拥有装备）

game.shop.Shop（商店系统）*/

import game.hero.Hero;

public class Equipment {
    public String name;
    public int attack;
    public int hp;
    public int armor;
    public int price;

    public Equipment(String name, int attack, int hp, int armor, int price) {
        this.name = name;
        this.attack = attack;
        this.hp = hp;
        this.armor = armor;
        this.price = price;
    }

    public void apply(Hero hero){}
}