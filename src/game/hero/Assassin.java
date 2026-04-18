package game.hero;

public class Assassin extends Hero {
    private float critRate; //暴击率
    private float critDamage; //暴击伤害
    public Assassin(String name,int hp){
        super(name,hp);
    }
    public Assassin(String name,int hp,int attack,int armor,int gold){
        super(name,hp,attack,armor,gold);
    }
    @Override
    public float attack(Hero hero) {
        float damage = super.attack(hero);
        if (Math.random() < critRate) {
            damage *= critDamage;
        }
        return damage;
    }
    public void addcrit(Hero hero, float value){
        if (Math.random() < critRate) {
            float damage = super.attack(hero);
            damage *= critDamage;
        }
    }
}