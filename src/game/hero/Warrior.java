package game.hero;

public class Warrior extends Hero {
    private float damageReduce; //免伤
    public Warrior(String name,int hp){
        super(name,hp);
    }
    public Warrior(String name,int hp,int attack,int armor,int gold){
        super(name,hp,attack,armor,gold);
    }
    @Override
    public float attack(Hero hero) {
        float damage = super.attack(hero);
        damage = damage * (1 - damageReduce);
        return damage;
    }
    public void addDamageReduce(float value){
        this.damageReduce += value;
    }
}
