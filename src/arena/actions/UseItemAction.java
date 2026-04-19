package arena.actions;

import arena.entities.Combatant;
import arena.entities.Player;
import arena.items.Item;
import arena.engine.BattleEngine;

public class UseItemAction implements Action {
    private Item item;

    public UseItemAction(Item item) {
        this.item = item;
    }

    public Item getItem() { return item; }

    @Override
    public void execute(Combatant source, Combatant target, BattleEngine engine) {
        engine.logMessage(source.getName() + " uses item: " + item.getName());
        item.use(source, target, engine);
        
        if (source instanceof Player) {
            ((Player) source).removeItem(item); // Remove from their inventory
        }
    }

    @Override
    public String getName() {
        return "Use Item: " + item.getName();
    }

    @Override
    public boolean requiresTarget() {
        return false;
    }
}
