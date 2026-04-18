package game.app;
// 作者---N1
/*项目结构 ↑

game.app.Game（主程序）

game.hero.Hero（抽象类）
  ↑
 ├── game.hero.Warrior
 ├── game.hero.Mage
 ├── game.hero.Assassin
 └── game.hero.Support

Skill（接口）------>技能类(具体去实现)

game.equipment.Equipment（装备类）  +    game.shop.Shop（商店系统）
 ├── game.equipment.equ1.Weapon
 ├── game.equipment.equ1.Armor
 └── game.equipment.equ1.Accessory

game.battle.Battle（战斗系统）

Exception（异常类）

N1其他想法
Debuff系统（减益效果）
状态系统（眩晕、沉默）
技能冷却系统（CD）
AI 战斗系统（已实现）
*/
public class Main{
    public static void main(String[] args){
        //基础功能测试

        //Hero系统测试

        //测试创建英雄
//        game.hero.Warrior gailun = new game.hero.Warrior("盖伦",500,50,50,100);
//        game.hero.Mage brand = new game.hero.Mage("火男布兰德",400,70,30,100);
//        game.hero.Assassin Tyrone = new game.hero.Assassin("男刀泰隆",300,60,40,100);
//        game.hero.Support Soraka = new game.hero.Support("索拉卡",200,50,50,100);
//
//        //测试英雄升级功能
//        gailun.levelUp();
//        System.out.println(gailun);
//
//        //Skills系统测试
//
//        //创建四个英雄的一技能
//        game.skill.Skills game.hero.skill = new game.skill.impl.DemaciaJustice();
//        game.skill.Skills skill2 = new game.skill.impl.PillarofFlame();
//        game.skill.Skills skill3 = new game.skill.impl.Rake();
//        game.skill.Skills skill4 = new game.skill.impl.Pray();
//
//        //给四个英雄添加技能
//        gailun.addSkill(game.hero.skill);
//        brand.addSkill(skill2);
//        Tyrone.addSkill(skill3);
//        Soraka.addSkill(skill4);
//
//        //增加测试敌人
//        game.hero.Warrior enemy1 = new game.hero.Warrior("测试敌人1",500,50,50,100);
//        game.hero.Warrior enemy2 = new game.hero.Warrior("测试敌人2",500,50,50,100);
//        game.hero.Warrior enemy3 = new game.hero.Warrior("测试敌人3",500,50,50,100);
//        game.hero.Warrior enemy4 = new game.hero.Warrior("测试敌人4",500,50,50,100);
//
//        //测试使用技能
//        gailun.useSkill(0,enemy1);
//        System.out.println(enemy1);
//        brand.useSkill(0,enemy2);
//        System.out.println(enemy2);
//
//        //Shop和Equipment系统测试
//
//        //测试创建装备
//        game.shop.Shop shop_gailun = new game.shop.Shop();
//        game.equipment.equ1.Weapon sword = new game.equipment.equ1.Weapon("多兰剑",20,0,0,50);
//        game.equipment.equ1.Armor armor = new game.equipment.equ1.Armor("锁子甲",0,100,20,40);
//        shop_gailun.buy(gailun , sword);
//        shop_gailun.buy(gailun , armor);
//
//
//        //测试Battle系统
//        game.battle.Battle.fight(gailun , brand);


        Game game = new Game();
        game.start();
    }
}
//OOP
//Object-oringed program
//Programmer-oringed program
/*
* three features
* inherit
* capsulation
* polymorphism
* - basic OOP
* Object is hard-code
* function is hard-code
* ----interface + Polymorphy
*
* reflection
*
* */