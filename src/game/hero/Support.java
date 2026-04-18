package game.hero;

public class Support extends Hero{
    public Support(String name,int hp){
        super(name,hp);
    }
    public Support(String name,int hp,int attack,int armor,int gold){
        super(name,hp,attack,armor,gold);
    }
    public void heal(Hero hero){
        hero.hp += 100;
    }
    public void shield(Hero hero){
        hero.shield += 50;
    }
    public void buff1(Hero hero){
        hero.movespeed += 10;
    }
    public void buff2(Hero hero){
        hero.attackspeed += 10;
    }
    public void addhp(int value){
        this.hp += value;
    }
}