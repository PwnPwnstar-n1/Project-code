package game.shop;

import game.hero.Hero;
import game.equipment.Equipment;
import game.exception.GoldNotEnoughException;
import java.util.ArrayList;
import java.util.List;
public class Shop {
    protected List<Equipment> items = new ArrayList<Equipment>();
    public void buy(Hero hero , Equipment eq) throws GoldNotEnoughException {
        if (hero.gold >= eq.price) {
            hero.gold -= eq.price;
            hero.equipments.add(eq);
            System.out.println(hero.name + " 买了 " + eq.name);
        } else {
            throw new GoldNotEnoughException(hero.name + " 没有足够的金币买" + eq.name);
        }
    }
}
