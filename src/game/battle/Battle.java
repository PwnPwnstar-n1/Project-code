package game.battle;

import game.hero.Hero;

/*
  项目目标:
    两个英雄战斗
    ↓
    轮流攻击
    ↓
    使用技能
    ↓
    直到一方死亡
    */
public class Battle {
    //设计战斗方法
    public static void fight(Hero h1, Hero h2) {
        while (h1.isAlive() && h2.isAlive()) {
            int round = 1;
            //h1攻击
            h1.attack(h2);
            if(h1.hasSkill()){
                int index = (int)(Math.random() * h1.getSkillCount());
                h1.useSkill(index , h2);
                }
            //h2攻击
            if (!h2.isAlive()) break;

            h2.attack(h1);
            if(h2.hasSkill()){
                int index = (int)(Math.random() * h2.getSkillCount());
                h2.useSkill(index , h1);
                }
            if (!h1.isAlive()) break;
            System.out.println("第" + round + "轮攻击");
            System.out.println(h1.name + "攻击" + h2.name);
            System.out.println(h2.name + "攻击" + h1.name);
            System.out.println(h2.name + "使用技能攻击" + h1.name);
            System.out.println(h1.name + "使用技能攻击" + h2.name);
            round++;
        }
    }
}
//public class game.battle.Battle {
//
//    public static void fight(game.hero.Hero h1, game.hero.Hero h2){
//
//        int round = 1;
//
//        while(h1.isAlive() && h2.isAlive()){
//
//            System.out.println("第" + round + "轮攻击");
//
//            // h1攻击
//            System.out.println(h1.name + "攻击" + h2.name);
//            h1.attack(h2);
//
//            if(!h2.isAlive()) break;
//
//            if(h1.hasSkill()){
//                h1.useSkill(0 , h2);
//            }
//
//            // h2攻击
//            System.out.println(h2.name + "攻击" + h1.name);
//            h2.attack(h1);
//
//            if(!h1.isAlive()) break;
//
//            if(h2.hasSkill()){
//                h2.useSkill(0 , h1);
//            }
//
//            round++;
//        }
//
//        System.out.println("战斗结束！");
//    }
//}
//public class game.battle.Battle {
//
//    public static void fight(game.hero.Hero h1, game.hero.Hero h2) {
//
//        int round = 1;
//
//        while (h1.isAlive() && h2.isAlive()) {
//
//            System.out.println("第" + round + "轮攻击");
//
//            System.out.println(h1.name + "攻击" + h2.name);
//            h1.attack(h2);
//
//            if (!h2.isAlive()) break;
//
//            if (h1.hasSkill()) {
//                h1.useSkill(0, h2);
//            }
//
//            if (!h2.isAlive()) break;
//
//            System.out.println(h2.name + "攻击" + h1.name);
//            h2.attack(h1);
//
//            if (!h1.isAlive()) break;
//
//            if (h2.hasSkill()) {
//                h2.useSkill(0, h1);
//            }
//
//            round++;
//        }
//
//        System.out.println("战斗结束！");
//    }
//}