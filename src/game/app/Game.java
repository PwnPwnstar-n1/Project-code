package game.app;
/*
game
 ├── game.hero
 │     ├── game.hero.Hero.java
 │     ├── game.hero.Warrior.java
 │     ├── game.hero.Mage.java
 │     └── game.hero.Assassin.java
 |     |__ game.hero.Support.java
 │
 ├── game.hero.skill
 │     ├── game.skill.Skills.java
 │     ├── game.skill.impl.DemaciaJustice.java
 │
 ├── equipment
 │     ├── game.equipment.Equipment.java
 │     ├── game.equipment.equ1.Weapon.java
 │     ├── game.equipment.equ1.Armor.java
 │
 ├── shop
 │     └── game.shop.Shop.java
 │
 ├── battle
 │     └── game.battle.Battle.java
 │
 ├── game.exception.GameException
 │     ├── game.exception.GoldNotEnoughException.java
 │
 └── main
       ├── game.app.Game.java
       └── game.app.Main.java*/


import game.hero.Mage;
import game.hero.Warrior;
import game.skill.Skills;
import game.skill.impl.DemaciaJustice;
import game.skill.impl.PillarofFlame;
import game.shop.Shop;
import game.equipment.equ1.Weapon;
import game.equipment.equ1.Accessory;
import game.battle.Battle;
import game.exception.GoldNotEnoughException;

public class Game {

    public void start(){

        //创建英雄
        Warrior gailun = new Warrior("盖伦",500,50,50,100);
        Mage brand = new Mage("布兰德",400,70,20,100);

        //学习技能
        Skills skill1 = new DemaciaJustice();
        gailun.addSkill(skill1);
        Skills skill2 = new PillarofFlame();
        brand.addSkill(skill2);

        //创建商店
        Shop shop1 = new Shop();
        Shop shop2 = new Shop();

        //创建装备
        Weapon sword1 = new Weapon("暴风大剑",80,20,0,10);
        Accessory accessory1 = new Accessory("魔法斗篷",100,20,0,10);

        //购买装备
        try{
            shop1.buy(gailun , sword1);
        }catch (GoldNotEnoughException e){
            System.out.println(e.getMessage());
        }
        try{
            shop2.buy(brand , accessory1);
        }catch (GoldNotEnoughException e){
            System.out.println(e.getMessage());
        }

        //开始战斗
        Battle.fight(gailun , brand);
        System.out.println(gailun);
        System.out.println(brand);

    }
}