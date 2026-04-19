package arena.entities;

import arena.items.Item;
import java.util.ArrayList;
import java.util.List;

public abstract class Player extends Combatant {
    private List<Item> inventory;

    public Player(String name, int maxHp, int attack, int defense, int speed) {
        super(name, maxHp, attack, defense, speed);
        this.inventory = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (inventory.size() < 2) {
            inventory.add(item);
        }
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public void removeItem(Item item) {
        inventory.remove(item);
    }
}
