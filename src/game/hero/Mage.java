package game.hero;

public class Mage extends Hero {
    private float magicPower; //法强
    private int mana; //蓝
    public Mage(String name,int hp){
        super(name,hp);
    }
    public Mage(String name,int hp,int attack,int armor,int gold){
        super(name,hp,attack,armor,gold);
    }
    @Override
    public float attack(Hero hero) {
    float damage = attack + magicPower;
    mana -= 20;
    return damage;
    }
    public void addmagicPower(float value){
        this.magicPower += value;
    }
}