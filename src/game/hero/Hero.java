package game.hero;

import java.util.ArrayList;
import java.util.List;
import game.skill.Skills;
import game.equipment.Equipment;
public abstract class Hero{
    public String name;
    protected int hp;
    protected int attack;
    protected int armor;
    public int gold;
    protected int level;
    public int mana;      // 法力
    protected int crit;      // 暴击率
    protected int dodge;     // 闪避
    protected int shield;    // 护盾
    protected int movespeed;
    protected int attackspeed;
    protected List<Skills> skills = new ArrayList<>(); //[0,1,2,3]
    public List<Equipment> equipments = new ArrayList<>();
    public Hero(String name,int hp){
        this.name = name;
        this.hp = hp;
        this.attack = 50;
        this.armor = 30;
        this.gold = 100;
        this.level = 1;
    }
    public Hero(String name,int hp,int attack,int armor,int gold){
        this(name,hp);
        this.attack = attack;
        this.armor = armor;
        this.gold = gold;
    }
    public void levelUp(){
        this.level++;
        this.attack += 10;
        this.armor += 5;
        this.hp += 50;
    }
    public void takeDamage(int damage){
        this.hp -= damage;
        if(this.hp < 0){
            this.hp = 0;
        }
    }
//    public void takeDamage(int damage) {
//    this.hp = Math.max(0, this.hp - damage);
//    }
    public void addHp(int value){
        this.hp += value;
    }
    public String toString(){
        return "英雄名:" + name +
                "\n等级:" + level +
                "\n攻击:" + attack +
                "\n血量:" + hp
                ;
    }
    public float attack(Hero hero){
    float damage = Math.max(0, this.attack - hero.armor);
    hero.hp = Math.max(0, hero.hp - (int)damage);
    return damage;
    }

    //给英雄增加技能
    public void addSkill(Skills skill){
        skills.add(skill);
    }
    //index  → 使用第几个技能
    //this   → 当前英雄
    //target → 目标英雄
    public void useSkill(int index , Hero target){
        skills.get(index).use(this , target);
    }
    public void equip(Equipment eq){
        equipments.add(eq);
        attack += eq.attack;
        hp += eq.hp;
        armor += eq.armor;
    }
    public boolean isAlive(){
        return hp > 0;
    }
    public boolean hasSkill(){
        return !skills.isEmpty();
    }
    public int getSkillCount(){
        return skills.size();
    }
    public int getAttackSpeed(){
        return attackspeed;
    }
    public int getMovespeed(){
        return movespeed;
    }
    public static void main(String[] args){

    }
}
