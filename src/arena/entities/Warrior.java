package arena.entities;

import arena.actions.Action;
import java.util.List;
import java.util.ArrayList;

public class Warrior extends Player {
    public Warrior() {
        super("Warrior", 260, 40, 20, 30);
    }

    @Override
    public List<Action> getAvailableActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new arena.actions.BasicAttackAction());
        actions.add(new arena.actions.DefendAction());
        if (getSkillCooldown() <= 0) {
            actions.add(new arena.actions.ShieldBashAction());
        }
        for (arena.items.Item item : getInventory()) {
            actions.add(new arena.actions.UseItemAction(item));
        }
        actions.add(new arena.actions.RestAction());
        return actions;
    }
}
